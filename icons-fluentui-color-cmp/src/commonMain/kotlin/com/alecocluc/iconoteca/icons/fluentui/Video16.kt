package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Video16: ImageVector
    get() {
        if (_Video16 != null) {
            return _Video16!!
        }
        _Video16 = ImageVector.Builder(
            name = "Video16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.08f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(10.9064f, 3.2027f), radius = 10.0776f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13.14f, 11.79f)
                lineTo(7.34f, 8f)
                lineToRelative(5.8f, -3.79f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.86f, 1f)
                verticalLineToRelative(5.57f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.86f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), start = Offset(8.5f, 8f), end = Offset(14.99f, 7.75f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(13.14f, 11.79f)
                lineTo(7.34f, 8f)
                lineToRelative(5.8f, -3.79f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.86f, 1f)
                verticalLineToRelative(5.57f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.86f, 1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-0.64f, 3.42f), radius = 14.8065f, tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 5.5f)
                curveTo(1f, 4.12f, 2.1f, 3f, 3.45f, 3f)
                horizontalLineToRelative(4.1f)
                arcTo(2.48f, 2.48f, 0f, false, true, 10f, 5.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.38f, -1.1f, 2.5f, -2.45f, 2.5f)
                horizontalLineToRelative(-4.1f)
                arcTo(2.48f, 2.48f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3B148A), 1f to Color(0xFF4B20A0), start = Offset(1.84f, 8f), end = Offset(2.83f, 12.03f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(2f, 9.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(7.5f, 10.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(3.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Video16!!
    }

@Suppress("ObjectPropertyName")
private var _Video16: ImageVector? = null
