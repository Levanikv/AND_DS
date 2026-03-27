package com.accor.designsystem.compose.painter

import android.content.Context
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.compose.rememberAsyncImagePainter
import coil3.intercept.Interceptor
import coil3.request.ErrorResult
import coil3.request.ImageRequest
import coil3.request.ImageResult
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.request.crossfade
import coil3.size.Size
import coil3.svg.SvgDecoder
import com.accor.designsystem.utils.hasEnoughMemory
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

@Composable
fun coilPainter(
    imageUrl: String?,
    placeholder: Painter? = null,
    error: Painter? = placeholder,
    contentScale: ContentScale = ContentScale.Crop,
): Painter = rememberAsyncImagePainter(
    model = ImageRequest.Builder(LocalContext.current)
        .allowHardware(Build.VERSION.SDK_INT >= Build.VERSION_CODES.P)
        .data(imageUrl)
        .size(Size.ORIGINAL)
        .crossfade(true)
        .decoderFactory(SvgDecoder.Factory(useViewBoundsAsIntrinsicSize = false))
        .build(),
    placeholder = placeholder,
    error = error,
    contentScale = contentScale,
)

@Composable
fun coilPainter(
    imagesUrl: ImmutableList<String>?,
    placeholder: Painter? = null,
    error: Painter? = placeholder,
    contentScale: ContentScale = ContentScale.Crop,
): ImmutableList<Painter> {
    val list = mutableListOf<Painter>()
    imagesUrl?.forEach {
        list += coilPainter(it, placeholder, error, contentScale)
    }
    return list.toImmutableList()
}

/**
 * Ensures an error is returned instead of rendering images that are likely to trigger memory errors
 * onDraw - but are not SO large as too cause a OOM exception during decode.
 */
class TooLargeImageInterceptor(private val context: Context) : Interceptor {

    override suspend fun intercept(chain: Interceptor.Chain): ImageResult =
        when (val result = chain.proceed()) {
            is ErrorResult -> result
            is SuccessResult -> {
                val sumPixels = result.image.width * result.image.height

                if (context.hasEnoughMemory() || sumPixels <= MAX_PIXELS) {
                    result
                } else {
                    ErrorResult(
                        chain.request.error(),
                        chain.request,
                        RuntimeException(
                            "Image was (probably) too large to render within memory constraints: " +
                                "${result.image.width} x ${result.image.height} > 1800 x 1800",
                        ),
                    )
                }
            }
        }

    companion object {

        private const val MAX_PIXELS = 1800 * 1800
    }
}
