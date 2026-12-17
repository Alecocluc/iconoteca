package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PaintBrush16: ImageVector
    get() {
        if (_PaintBrush16 != null) {
            return _PaintBrush16!!
        }
        _PaintBrush16 = ImageVector.Builder(
            name = "PaintBrush16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.09f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), start = Offset(6f, -1.19f), end = Offset(9.95f, 10.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFAC80FF), 1f to Color(0xFF5750E2), start = Offset(3f, 4.85f), end = Offset(3.68f, 16.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 7.5f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5750E2), start = Offset(5.38f, 7.13f), end = Offset(5.45f, 8.26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(8f, -0.11f), end = Offset(11.29f, 3.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 1f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(1f)
                horizontalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(8f, -0.11f), end = Offset(11.29f, 3.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 3.5f)
                verticalLineTo(1f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
        }.build()
        return _PaintBrush16!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush16: ImageVector? = null
