package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Sport16: ImageVector
    get() {
        if (_Sport16 != null) {
            return _Sport16!!
        }
        _Sport16 = ImageVector.Builder(
            name = "Sport16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.98f to Color(0xFFFF921F), center = Offset(10.99f, 17.73f), radius = 19.2202f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.59f to Color(0xFFAA1D2D), 0.93f to Color(0x1AEB4824), center = Offset(5.38f, 10.63f), radius = 6.4818f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(4f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.71f to Color(0xFF8E250B), 0.9f to Color(0x008E250B), start = Offset(13.66f, 2.51f), end = Offset(7.76f, 8.41f), tileMode = TileMode.Clamp),
                fillAlpha = 0.6f,
            ) {
                moveToRelative(6.24f, 2.07f)
                lineToRelative(3.49f, 3.5f)
                lineToRelative(0.82f, -0.83f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 0.11f, -3.62f)
                curveToRelative(0.37f, 0.08f, 0.72f, 0.2f, 1.06f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, false, -0.44f, 2.55f)
                lineToRelative(1.74f, -1.75f)
                curveToRelative(0.26f, 0.22f, 0.5f, 0.45f, 0.7f, 0.71f)
                lineToRelative(-1.74f, 1.74f)
                arcToRelative(2f, 2f, 0f, false, false, 2.55f, -0.44f)
                curveToRelative(0.15f, 0.34f, 0.27f, 0.7f, 0.35f, 1.06f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -3.62f, 0.1f)
                lineToRelative(-0.82f, 0.83f)
                lineToRelative(3.49f, 3.5f)
                curveToRelative(-0.2f, 0.26f, -0.42f, 0.51f, -0.67f, 0.74f)
                lineTo(9.73f, 6.98f)
                lineTo(6.85f, 9.85f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(2.87f, -2.88f)
                lineTo(5.5f, 2.74f)
                curveToRelative(0.23f, -0.25f, 0.48f, -0.47f, 0.75f, -0.67f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFFAE5606), 1f to Color(0xFF944600), center = Offset(1.8144f, 6.4027f), radius = 11.7003f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2.5f, 6f)
                curveTo(1.67f, 6f, 1f, 6.67f, 1f, 7.5f)
                verticalLineToRelative(1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 3.5f, 6f)
                horizontalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.63f to Color(0x00FFA43D), 0.93f to Color(0xFFFFA43D), center = Offset(4.2877f, 17.3851f), radius = 13.3182f, tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(2.5f, 6f)
                curveTo(1.67f, 6f, 1f, 6.67f, 1f, 7.5f)
                verticalLineToRelative(1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 3.5f, 6f)
                horizontalLineToRelative(-1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFC470)),
            ) {
                moveTo(5.1f, 9.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(5.1f, 9.4f)
                close()
            }
        }.build()
        return _Sport16!!
    }

@Suppress("ObjectPropertyName")
private var _Sport16: ImageVector? = null
