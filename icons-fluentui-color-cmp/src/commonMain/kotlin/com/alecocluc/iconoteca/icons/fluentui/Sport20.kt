package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Sport20: ImageVector
    get() {
        if (_Sport20 != null) {
            return _Sport20!!
        }
        _Sport20 = ImageVector.Builder(
            name = "Sport20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.98f to Color(0xFFFF921F), center = Offset(13.61f, 20.25f), radius = 20.9675f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, -12f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.59f to Color(0xFFAA1D2D), 0.93f to Color(0x1AEB4824), center = Offset(7.5f, 12.5f), radius = 7.0711f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(6f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, -12f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.71f to Color(0xFF8E250B), 0.9f to Color(0x008E250B), start = Offset(16.44f, 3.75f), end = Offset(9.93f, 10.26f), tileMode = TileMode.Clamp),
                fillAlpha = 0.6f,
            ) {
                moveTo(14.59f, 2.58f)
                arcToRelative(2f, 2f, 0f, false, false, -0.31f, 2.44f)
                lineToRelative(1.6f, -1.6f)
                curveToRelative(0.25f, 0.21f, 0.49f, 0.45f, 0.7f, 0.7f)
                lineToRelative(-1.6f, 1.6f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.44f, -0.3f)
                curveToRelative(0.15f, 0.31f, 0.27f, 0.64f, 0.37f, 0.99f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -3.53f, 0.04f)
                lineTo(12.71f, 8f)
                lineToRelative(3.87f, 3.87f)
                curveToRelative(-0.21f, 0.26f, -0.45f, 0.5f, -0.7f, 0.71f)
                lineTo(12f, 8.71f)
                lineToRelative(-3.87f, 3.87f)
                curveToRelative(-0.26f, -0.21f, -0.5f, -0.45f, -0.71f, -0.7f)
                lineTo(11.29f, 8f)
                lineTo(7.42f, 4.13f)
                curveToRelative(0.21f, -0.26f, 0.45f, -0.5f, 0.7f, -0.71f)
                lineTo(12f, 7.29f)
                lineToRelative(1.55f, -1.55f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 0.04f, -3.53f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.22f, 1f, 0.37f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFFAE5606), 1f to Color(0xFF944600), center = Offset(3f, 7.5f), radius = 14.3003f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8.5f)
                curveTo(2f, 7.67f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineTo(5f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(8.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.63f to Color(0x00FFA43D), 0.93f to Color(0xFFFFA43D), center = Offset(6.018f, 20.9158f), radius = 16.2778f, tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(2f, 8.5f)
                curveTo(2f, 7.67f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineTo(5f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(8.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFC470)),
            ) {
                moveTo(6.15f, 11.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Sport20!!
    }

@Suppress("ObjectPropertyName")
private var _Sport20: ImageVector? = null
