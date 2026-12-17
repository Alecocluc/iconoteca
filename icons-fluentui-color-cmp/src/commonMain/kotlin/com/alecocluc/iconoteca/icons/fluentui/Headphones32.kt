package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headphones32: ImageVector
    get() {
        if (_Headphones32 != null) {
            return _Headphones32!!
        }
        _Headphones32 = ImageVector.Builder(
            name = "Headphones32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(-6.44f, 4.51f), end = Offset(1.79f, 22.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 15.5f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 23f, 0f)
                verticalLineTo(18f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-2.5f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, -27f, 0f)
                verticalLineTo(18f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-7.64f, 2f), end = Offset(-4.55f, 15.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 15.5f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 23f, 0f)
                verticalLineTo(18f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-2.5f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, -27f, 0f)
                verticalLineTo(18f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(28f, 18f), end = Offset(28f, 29.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 25.5f)
                curveToRelative(0f, 1.56f, 0.8f, 2.93f, 2f, 3.74f)
                lineToRelative(2f, -5.74f)
                lineTo(4f, 18f)
                horizontalLineTo(2f)
                verticalLineToRelative(7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(28f, 18f), end = Offset(28f, 29.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(29f, 25.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -2f, 3.74f)
                lineToRelative(-2f, -5.74f)
                lineToRelative(2f, -5.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(13.81f, 18f), end = Offset(13.81f, 30f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 29.24f)
                verticalLineTo(18f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.5f)
                curveToRelative(-0.93f, 0f, -1.78f, -0.28f, -2.5f, -0.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(13.81f, 18f), end = Offset(13.81f, 30f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 18f)
                verticalLineToRelative(11.24f)
                curveToRelative(-0.71f, 0.48f, -1.57f, 0.76f, -2.5f, 0.76f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _Headphones32!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones32: ImageVector? = null
