package com.accor.designsystem.dam

import androidx.annotation.FloatRange
import androidx.annotation.IntRange
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import com.accor.designsystem.compose.painter.coilPainter
import com.accor.designsystem.compose.utils.isDeviceLarge

internal interface DynamicMediaQueryParameter {

    fun getQueryParameter(): String
}

object DynamicMedia {

    private const val MAX_QUALITY = 100L
    private const val UNSHARP_MASKING_MAX_AMOUNT = 5.0
    private const val UNSHARP_MASKING_MAX_RADIUS = 250.0
    private const val UNSHARP_MASKING_MAX_THRESHOLD = 255L

    enum class Flip(
        val value: String,
    ) : DynamicMediaQueryParameter {

        LEFT_RIGHT("lr"),
        UP_DOWN("ud"),
        LEFT_RIGHT_UP_DOWN("lrud");

        override fun getQueryParameter() = "flip=$value"
    }

    enum class Format(
        val value: String,
    ) : DynamicMediaQueryParameter {

        JPEG("jpeg"),
        JPEG_GRAY("jpeg,gray"),
        PNG("png"),
        GIF("gif");

        override fun getQueryParameter() = "fmt=$value"
    }

    @SuppressWarnings("MagicNumber")
    enum class SmartCrop(
        private val widthRatio: Int,
        private val heightRatio: Int,
    ) {

        ONE_BY_ONE(1, 1),
        THREE_BY_TWO(3, 2),
        EIGHT_BY_TEN(8, 10),
        THIRTEEN_BY_FIVE(13, 5),
        FOUR_BY_THREE(4, 3),
        SIXTEEN_BY_NINE(16, 9),
        ELEVEN_BY_FIVE(11, 5),
        SIX_BY_FIVE(6, 5),
        NINE_BY_SIXTEEN(9, 16);

        val queryValue get() = "${widthRatio}by$heightRatio"
        val ratioValue get() = widthRatio.toFloat() / heightRatio.toFloat()
    }

    /**
     * Device Pixel Ratio
     * A requested 100*100 image will be delivering in 200*200 size with dpr 2
     */
    enum class DevicePixelRatio(val value: String) : DynamicMediaQueryParameter {

        DPR_2("on,2"),
        DPR_3("on,3"),
        DPR_OFF("off");

        override fun getQueryParameter() = "dpr=$value"
    }

    /**
     * Resampling mode
     * Chooses the resampling and/or interpolation algorithm to be used for scaling image data
     */
    enum class ResMode(val value: String) : DynamicMediaQueryParameter {

        BILIN("bilin"),
        BICUB("bicub"),
        SHARP_2("sharp2"),
        BICHARP("bicharp");

        override fun getQueryParameter() = "resmode=$value"
    }

    /**
     * JPG encoding quality
     */
    data class Quality(
        @IntRange(0, MAX_QUALITY)
        val value: Int,
        /**
         * RGB chromaticity downsampling
         */
        val downSampling: QualityDownSampling? = null,
    ) : DynamicMediaQueryParameter {

        override fun getQueryParameter() = buildString {
            append("qlt=$value")
            if (downSampling != null) {
                append(downSampling.value)
            }
        }
    }

    enum class QualityDownSampling(
        val value: String,
    ) {

        ENABLED(",1"),
        DISABLED(",0")
    }

    /**
     * Unsharp masking is an industry standard filter for sharpening
     */
    data class UnsharpMasking(
        @FloatRange(0.0, UNSHARP_MASKING_MAX_AMOUNT)
        val amount: Float = 0f,
        @FloatRange(0.0, UNSHARP_MASKING_MAX_RADIUS)
        val radius: Float = 0f,
        @IntRange(0, UNSHARP_MASKING_MAX_THRESHOLD)
        val threshold: Int = 0,
        val monochrome: Boolean = true,
    ) : DynamicMediaQueryParameter {

        override fun getQueryParameter() = buildString {
            append("op_usm=$amount,$radius,$threshold")
            append(if (monochrome) ",0" else ",1")
        }
    }

    data class Configuration(
        val smartCrop: SmartCrop? = null,
        val dpr: DevicePixelRatio? = null,
        val width: Int? = null,
        val height: Int? = null,
        val resMode: ResMode? = null,
        val format: Format? = null,
        val quality: Quality? = null,
        val flip: Flip? = null,
        val unsharpMasking: UnsharpMasking? = null,
    )
}

fun String.toDynamicMediaUrl(
    configuration: DynamicMedia.Configuration?,
): String {
    val args = buildList {
        configuration?.let {
            if (it.width != null) {
                add("wid=${it.width}")
            }
            if (it.height != null) {
                add("hei=${it.height}")
            }
            if (it.dpr != null) {
                add(it.dpr.getQueryParameter())
            }
            if (it.resMode != null) {
                add(it.resMode.getQueryParameter())
            }
            if (it.format != null) {
                add(it.format.getQueryParameter())
            }
            if (it.quality != null) {
                add(it.quality.getQueryParameter())
            }
            if (it.flip != null) {
                add(it.flip.getQueryParameter())
            }
            if (it.unsharpMasking != null) {
                add(it.unsharpMasking.getQueryParameter())
            }
        }
    }
    val imageUrlBuilder = buildString {
        append(this@toDynamicMediaUrl)
        if (configuration?.smartCrop != null) {
            append(':')
            append(configuration.smartCrop.queryValue)
        }
        if (args.isNotEmpty()) {
            append('?')
            append(args.joinToString("&"))
        }
    }
    return imageUrlBuilder
}

@Composable
fun dynamicMediaPainter(
    imageUrl: String?,
    configuration: DynamicMedia.Configuration? = null,
    placeholder: Painter? = null,
    error: Painter? = placeholder,
    contentScale: ContentScale = ContentScale.Crop,
) = coilPainter(
    imageUrl = imageUrl?.toDynamicMediaUrl(configuration),
    placeholder = placeholder,
    error = error,
    contentScale = contentScale,
)

@Composable
fun largeImageDynamicMediaPainter(
    imageUrl: String?,
    smartCrop: DynamicMedia.SmartCrop? = null,
    placeholder: Painter? = null,
    error: Painter? = placeholder,
    contentScale: ContentScale = ContentScale.Crop,
): Painter {
    val damConfiguration = DynamicMedia.Configuration(
        smartCrop = smartCrop,
        dpr = if (isDeviceLarge()) {
            DynamicMedia.DevicePixelRatio.DPR_2
        } else {
            null
        },
    )

    return dynamicMediaPainter(
        imageUrl = imageUrl,
        configuration = damConfiguration,
        placeholder = placeholder,
        error = error,
        contentScale = contentScale,
    )
}
