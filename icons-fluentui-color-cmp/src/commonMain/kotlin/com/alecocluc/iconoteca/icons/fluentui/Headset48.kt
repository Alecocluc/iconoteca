package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headset48: ImageVector
    get() {
        if (_Headset48 != null) {
            return _Headset48!!
        }
        _Headset48 = ImageVector.Builder(
            name = "Headset48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9CA5AD), 1f to Color(0xFF70777D), start = Offset(15.83f, 38.71f), end = Offset(12.99f, 30.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.25f, 31f)
                lineTo(10f, 32f)
                curveToRelative(0f, 4.56f, 3.7f, 8.25f, 8.25f, 8.25f)
                horizontalLineTo(20f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-1.75f)
                arcTo(5.75f, 5.75f, 0f, false, true, 12.5f, 32f)
                lineToRelative(-1.25f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF383B3D), 1f to Color(0xFF70777D), start = Offset(27.75f, 42.75f), end = Offset(19.28f, 37.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(29f, 39f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(0f, 4f), end = Offset(3.35f, 18.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 18f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, 23f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1f, 1.5f)
                lineTo(38f, 20f)
                verticalLineToRelative(-2f)
                arcToRelative(14f, 14f, 0f, true, false, -28f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(1f, -1.5f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(24f, 20f), end = Offset(24f, 32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 20f)
                horizontalLineToRelative(5.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(12.5f)
                lineTo(11f, 26f)
                lineToRelative(1.5f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(24f, 20f), end = Offset(24f, 32f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(35.5f, 31.62f)
                lineToRelative(1.5f, -5.8f)
                lineTo(35.5f, 20f)
                horizontalLineToRelative(-5.25f)
                curveTo(29.01f, 20f, 28f, 21f, 28f, 22.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.62f, 0f, 1.22f, -0.13f, 1.75f, -0.38f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(24f, 20f), end = Offset(23.72f, 31.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 20f)
                horizontalLineTo(10f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(24f, 20f), end = Offset(23.72f, 31.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(35.5f, 31.62f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 2.5f, -3.87f)
                verticalLineTo(20f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(11.62f)
                close()
            }
        }.build()
        return _Headset48!!
    }

@Suppress("ObjectPropertyName")
private var _Headset48: ImageVector? = null
