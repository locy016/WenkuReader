package com.aryan.reader

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsIgnoringVisibility
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.outlined.FileOpen
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aryan.reader.shared.ui.LocalSharedPageLayout
import com.aryan.reader.shared.ui.SharedLibrarySurfaceStyle

internal val LibrarySurfaceShape = RoundedCornerShape(4.dp)
internal val LibraryPanelShape = RoundedCornerShape(12.dp)
internal val FloatingToolbarShape = RoundedCornerShape(percent = 50)

@Composable
internal fun librarySurfaceStyle(): SharedLibrarySurfaceStyle {
    val colors = MaterialTheme.colorScheme
    return remember(colors) {
        SharedLibrarySurfaceStyle(
            shape = LibraryPanelShape,
            outline = BorderStroke(
                1.dp,
                Brush.linearGradient(
                    listOf(colors.outlineVariant.copy(alpha = 0.85f), colors.outlineVariant.copy(alpha = 0.48f)),
                ),
            ),
            activeOutline = BorderStroke(
                1.dp,
                Brush.linearGradient(
                    listOf(colors.primary.copy(alpha = 0.88f), colors.tertiary.copy(alpha = 0.60f)),
                ),
            ),
            listOutline = BorderStroke(0.5.dp, colors.outlineVariant.copy(alpha = 0.55f)),
        )
    }
}

@Composable
internal fun LibraryHomeActions(onImport: () -> Unit, onContinueReading: (() -> Unit)?) {
    Surface(
        modifier = floatingToolbarModifier(
            maxWidth = if (onContinueReading == null) 212.dp else 344.dp,
            bottomInset = 12.dp,
            modifier = Modifier.padding(top = 8.dp),
        ).testTag("WenkuFloatingLibraryToolbar"),
        shape = FloatingToolbarShape,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.94f),
        shadowElevation = 6.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LibraryHomeAction(
                icon = Icons.Outlined.FileOpen,
                label = stringResource(R.string.unified_library_import),
                onClick = onImport,
                modifier = Modifier.weight(1f).testTag("UnifiedLibraryImport"),
            )
            if (onContinueReading != null) {
                LibraryHomeAction(
                    icon = Icons.AutoMirrored.Filled.MenuBook,
                    label = stringResource(R.string.unified_library_continue_reading),
                    onClick = onContinueReading,
                    emphasized = true,
                    modifier = Modifier.weight(1f).testTag("UnifiedLibraryContinueReading"),
                )
            }
        }
    }
}

@Composable
internal fun floatingToolbarModifier(
    maxWidth: Dp,
    bottomInset: Dp,
    modifier: Modifier = Modifier,
): Modifier {
    val margin = LocalSharedPageLayout.current?.horizontalMargin ?: 16.dp
    return modifier.fillMaxWidth()
        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
        .padding(start = margin, end = margin, bottom = bottomInset)
        .wrapContentWidth()
        .widthIn(max = maxWidth)
        .fillMaxWidth()
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun readerPageInfoBottomInset(clearance: Dp = 0.dp): Dp {
    val safeBottom = WindowInsets.navigationBarsIgnoringVisibility.union(WindowInsets.displayCutout)
        .asPaddingValues().calculateBottomPadding()
    return (safeBottom + clearance).coerceAtLeast(12.dp)
}

@Composable
internal fun readerFloatingPageInfoModifier(
    maxWidth: Dp,
    bottomInset: Dp,
    backgroundColor: Color,
    shadowElevation: Dp = 4.dp,
): Modifier = floatingToolbarModifier(maxWidth, bottomInset)
    .shadow(shadowElevation, FloatingToolbarShape, clip = false)
    .background(backgroundColor.copy(alpha = 0.94f), FloatingToolbarShape)

@Composable
private fun LibraryHomeAction(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    emphasized: Boolean = false,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp).semantics { role = Role.Button },
        shape = FloatingToolbarShape,
        color = if (emphasized) colors.primary.copy(alpha = 0.18f).compositeOver(colors.surfaceContainerHigh) else Color.Transparent,
        contentColor = colors.onSurface,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Text(label, style = MaterialTheme.typography.labelLarge)
        }
    }
}
