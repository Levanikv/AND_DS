package com.accor.designsystem.compose.story

import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieAnimatable
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun StoryAnimation(lottieRawRes: Int, currentPage: Int) {
    val animatable = rememberLottieAnimatable()
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(lottieRawRes))

    LaunchedEffect(currentPage, composition) {
        animatable.animate(composition)
    }

    LottieAnimation(
        modifier = Modifier
            .requiredSize(58.dp)
            .offset(
                x = LOTTIE_ALIGNMENT.dp
            ),
        composition = composition,
        progress = { animatable.progress },
    )
}

@Composable
fun StoryAnimation(lottieAssetAsString: String, currentPage: Int) {
    val animatable = rememberLottieAnimatable()
    val composition by rememberLottieComposition(LottieCompositionSpec.JsonString(lottieAssetAsString))

    LaunchedEffect(currentPage, composition) {
        animatable.animate(composition)
    }

    LottieAnimation(
        modifier = Modifier
            .requiredSize(58.dp)
            .offset(
                x = LOTTIE_ALIGNMENT.dp
            ),
        composition = composition,
        progress = { animatable.progress },
    )
}

private const val LOTTIE_ALIGNMENT = -2
