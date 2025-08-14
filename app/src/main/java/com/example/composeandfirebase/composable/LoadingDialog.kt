package com.example.composeandfirebase.composable

import android.view.animation.DecelerateInterpolator
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.interpolator.view.animation.FastOutSlowInInterpolator


@Composable
fun LoadingDialog(
    animateTrigger: MutableState<Boolean>,
    animationDurationMillis: Long = 400,
    onDismissRequest: () -> Unit,
) {

    LaunchedEffect(key1 = Unit) {
        animateTrigger.value = true
    }

    Dialog(
        onDismissRequest = {
            onDismissRequest()
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        AnimatedLoadingDialog(
            visible = animateTrigger.value,
            animationDurationMillis = animationDurationMillis.toInt(),
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color(0xBE000000))
                        .padding(25.dp)
                        .align(Alignment.Center)
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(44.dp),
                        color = Color.White,
                        strokeWidth = 4.dp,
                        trackColor = Color.Black,
                        strokeCap = StrokeCap.Round
                    )
                }
            }
        }
    }
}

@Composable
internal fun AnimatedLoadingDialog(
    visible: Boolean,
    animationDurationMillis: Int,
    content: @Composable AnimatedVisibilityScope.() -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInHorizontally(
            animationSpec = tween(
                animationDurationMillis,
                delayMillis = 150,
                easing = {
                    FastOutSlowInInterpolator().getInterpolation(it)
                }
            ),
            initialOffsetX = { -it }
        ) + fadeIn(
            animationSpec = tween(
                animationDurationMillis,
                delayMillis = 150,
                easing = {
                    DecelerateInterpolator().getInterpolation(it)
                }
            ),
        ),
        exit = slideOutHorizontally(
            animationSpec = tween(
                animationDurationMillis - 200,
                easing = {
                    FastOutSlowInInterpolator().getInterpolation(it)
                }
            ),
            targetOffsetX = { it }
        ) + fadeOut(
            animationSpec = tween(
                animationDurationMillis - 300,
                easing = {
                    FastOutSlowInInterpolator().getInterpolation(it)
                }
            ),
        ),
        content = content
    )
}
