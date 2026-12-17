package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Video20: ImageVector
    get() {
        if (_Video20 != null) {
            return _Video20!!
        }
        _Video20 = ImageVector.Builder(
            name = "Video20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.08f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(14.0051f, 4.0013f), radius = 12.3693f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16.04f, 14.78f)
                lineTo(14f, 13.38f)
                lineTo(9.2f, 9.79f)
                lineTo(13.4f, 7f)
                lineToRelative(2.64f, -1.78f)
                curveToRelative(0.83f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), start = Offset(11.64f, 10f), end = Offset(17.99f, 9.76f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(16.04f, 14.78f)
                lineTo(14f, 13.38f)
                lineTo(9.2f, 9.79f)
                lineTo(13.4f, 7f)
                lineToRelative(2.64f, -1.78f)
                curveToRelative(0.83f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(0f, 4.5f), radius = 17.9321f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3B148A), 1f to Color(0xFF4B20A0), start = Offset(2.8f, 10f), end = Offset(4.15f, 15.34f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(3f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(5f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(10f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Video20!!
    }

@Suppress("ObjectPropertyName")
private var _Video20: ImageVector? = null
