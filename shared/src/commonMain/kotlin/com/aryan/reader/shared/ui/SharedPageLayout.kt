package com.aryan.reader.shared.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class SharedPageLayout(
    val horizontalMargin: Dp,
    val contentMaxWidth: Dp = 1080.dp,
    val settingsMaxWidth: Dp = 720.dp,
)

/** Lets a host align page content and chrome while preserving other hosts' layout defaults. */
val LocalSharedPageLayout = staticCompositionLocalOf<SharedPageLayout?> { null }

@Composable
internal fun Modifier.sharedPageWidth(maxWidth: Dp): Modifier =
    fillMaxWidth().windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
        .wrapContentWidth().widthIn(max = maxWidth).fillMaxWidth()
