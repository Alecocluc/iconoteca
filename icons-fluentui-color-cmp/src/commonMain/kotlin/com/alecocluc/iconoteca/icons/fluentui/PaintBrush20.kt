package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PaintBrush20: ImageVector
    get() {
        if (_PaintBrush20 != null) {
            return _PaintBrush20!!
        }
        _PaintBrush20 = ImageVector.Builder(
            name = "PaintBrush20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.09f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), start = Offset(8f, -0.5f), end = Offset(13f, 12.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(10f)
                horizontalLineTo(5f)
                verticalLineTo(2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFAC80FF), 1f to Color(0xFF5750E2), start = Offset(5f, 6.5f), end = Offset(5.87f, 20.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(15f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF5750E2), start = Offset(7.38f, 9.13f), end = Offset(7.45f, 10.26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(10f, 0.89f), end = Offset(13.29f, 4.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 4.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(10f, 0.89f), end = Offset(13.29f, 4.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _PaintBrush20!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush20: ImageVector? = null
