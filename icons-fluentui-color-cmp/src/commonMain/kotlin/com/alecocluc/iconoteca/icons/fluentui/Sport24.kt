package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Sport24: ImageVector
    get() {
        if (_Sport24 != null) {
            return _Sport24!!
        }
        _Sport24 = ImageVector.Builder(
            name = "Sport24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.98f to Color(0xFFFF921F), center = Offset(16.15f, 26.33f), radius = 27.9566f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.59f to Color(0xFFAA1D2D), 0.93f to Color(0x1AEB4824), center = Offset(8f, 16f), radius = 9.4281f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(6f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.71f to Color(0xFF8E250B), 0.9f to Color(0x008E250B), start = Offset(20.05f, 4.19f), end = Offset(11.58f, 12.67f), tileMode = TileMode.Clamp),
                fillAlpha = 0.6f,
            ) {
                moveToRelative(9.47f, 3.4f)
                lineToRelative(5.03f, 5.04f)
                lineToRelative(0.76f, -0.76f)
                arcToRelative(4.23f, 4.23f, 0f, false, true, 0.53f, -5.48f)
                curveToRelative(0.6f, 0.14f, 1.17f, 0.34f, 1.7f, 0.6f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.14f, 3.8f)
                lineToRelative(2.75f, -2.76f)
                curveToRelative(0.39f, 0.32f, 0.74f, 0.67f, 1.06f, 1.06f)
                lineToRelative(-2.75f, 2.75f)
                arcTo(2.74f, 2.74f, 0f, false, false, 21.2f, 6.5f)
                curveToRelative(0.26f, 0.54f, 0.46f, 1.11f, 0.6f, 1.71f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, -5.48f, 0.53f)
                lineToRelative(-0.76f, 0.76f)
                lineToRelative(5.03f, 5.03f)
                curveToRelative(-0.28f, 0.42f, -0.6f, 0.8f, -0.96f, 1.16f)
                lineToRelative(-5.13f, -5.13f)
                lineToRelative(-3.97f, 3.97f)
                lineToRelative(-1.06f, -1.06f)
                lineToRelative(3.97f, -3.97f)
                lineTo(8.3f, 4.37f)
                curveToRelative(0.36f, -0.35f, 0.74f, -0.68f, 1.16f, -0.96f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFFAE5606), 1f to Color(0xFF944600), center = Offset(3.1808f, 9.5935f), radius = 16.9004f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4.25f, 9f)
                curveTo(3.01f, 9f, 2f, 10f, 2f, 11.25f)
                verticalLineToRelative(2f)
                arcTo(8.75f, 8.75f, 0f, false, false, 10.75f, 22f)
                horizontalLineToRelative(2f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-2f)
                arcTo(8.75f, 8.75f, 0f, false, false, 6.25f, 9f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.63f to Color(0x00FFA43D), 0.93f to Color(0xFFFFA43D), center = Offset(6.7488f, 25.4444f), radius = 19.2374f, tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(4.25f, 9f)
                curveTo(3.01f, 9f, 2f, 10f, 2f, 11.25f)
                verticalLineToRelative(2f)
                arcTo(8.75f, 8.75f, 0f, false, false, 10.75f, 22f)
                horizontalLineToRelative(2f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-2f)
                arcTo(8.75f, 8.75f, 0f, false, false, 6.25f, 9f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFFFC470)),
            ) {
                moveTo(7.78f, 13.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                close()
            }
        }.build()
        return _Sport24!!
    }

@Suppress("ObjectPropertyName")
private var _Sport24: ImageVector? = null
