package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Receipt28: ImageVector
    get() {
        if (_Receipt28 != null) {
            return _Receipt28!!
        }
        _Receipt28 = ImageVector.Builder(
            name = "Receipt28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFE8401), 1f to Color(0xFFCA6407), start = Offset(25f, 20.2f), end = Offset(18.42f, 21.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 17f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(18f)
                verticalLineToRelative(-8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 0.64f to Color(0xFFFFB357), 1f to Color(0xFFFF921F), start = Offset(6.09f, 3.79f), end = Offset(13.26f, 24.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(11.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 5.75f)
                verticalLineTo(25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(5.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(5.2f, 8f), end = Offset(16.81f, 18.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 8.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(5.2f, 8f), end = Offset(16.81f, 18.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 13.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFCA6407), start = Offset(5.2f, 8f), end = Offset(16.81f, 18.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Receipt28!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt28: ImageVector? = null
