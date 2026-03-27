package com.accor.designsystem.carousel

import android.os.Parcelable
import androidx.annotation.ColorRes
import androidx.annotation.DimenRes
import androidx.annotation.DrawableRes
import com.accor.designsystem.R
import kotlinx.parcelize.Parcelize
import java.io.Serializable

sealed class CarouselItem(
    open val source: String?,
    open val contractualLabel: String?,
    open val clickable: Boolean,
) : Serializable

@Parcelize
data class CarouselImage(
    override val source: String?,
    override val contractualLabel: String?,
    override val clickable: Boolean = true,
    val text: String = "",
    val mediaType: CarouselMediaType = CarouselMediaType.PICTURE,
    @DrawableRes
    val iconRes: Int = -1,
    val maskType: MaskType? = null,
    val category: Int = 0,
) : CarouselItem(source, contractualLabel, clickable), Parcelable {

    sealed class MaskType(
        @ColorRes
        open val colorResId: Int,
        @DimenRes
        open val heightResId: Int,
    ) : Serializable, Parcelable {

        @Parcelize
        data class BottomLeft(
            @ColorRes
            override val colorResId: Int = R.color.CarouselMaskColor,
            @DimenRes
            override val heightResId: Int = R.dimen.item_carousel_mask_height,
        ) : Serializable, MaskType(colorResId, heightResId)

        @Parcelize
        data class BottomRight(
            @ColorRes
            override val colorResId: Int = R.color.CarouselMaskColor,
            @DimenRes
            override val heightResId: Int = R.dimen.item_carousel_mask_height,
        ) : Serializable, MaskType(colorResId, heightResId)
    }
}

enum class CarouselMediaType {
    PICTURE,
    VIDEO,
    VIEW_360,
}

@Parcelize
data class CarouselGalleryMap(
    val key: Int,
    val values: List<CarouselGalleryRow>,
) : Parcelable

@Parcelize
sealed class CarouselGalleryRow(
    open val key: Int,
    open val category: Int,
) : Parcelable {

    data class SoloMedia(
        override val category: Int = 0,
        val media: GalleryShowcaseMedia,
    ) : CarouselGalleryRow(key = category + media.hashCode(), category = category) {

        override fun getSize() = 1
    }

    data class DuoMedia(
        override val category: Int = 0,
        val mediaLeft: GalleryShowcaseMedia,
        val mediaRight: GalleryShowcaseMedia,
    ) : CarouselGalleryRow(key = category + mediaLeft.hashCode() + mediaRight.hashCode(), category = category) {

        override fun getSize() = 2
    }

    abstract fun getSize(): Int
}

@Parcelize
data class GalleryShowcaseMedia(
    val url: String?,
    val videoUrl: String?,
    val type: Type,
) : Parcelable {

    enum class Type {

        IMAGE,
        VIDEO,
    }
}
