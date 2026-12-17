package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Video28: ImageVector
    get() {
        if (_Video28 != null) {
            return _Video28!!
        }
        _Video28 = ImageVector.Builder(
            name = "Video28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.08f to Color(0xFFF08AF4), 0.39f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(20.1f, 3.93f), radius = 21.518f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.5f, 14f)
                lineToRelative(9.84f, -6.7f)
                arcTo(1.7f, 1.7f, 0f, false, true, 26f, 8.72f)
                verticalLineTo(19.3f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, -2.66f, 1.4f)
                lineTo(13.5f, 14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), start = Offset(16.61f, 14f), end = Offset(25.99f, 13.71f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveToRelative(13.5f, 14f)
                lineToRelative(9.84f, -6.7f)
                arcTo(1.7f, 1.7f, 0f, false, true, 26f, 8.72f)
                verticalLineTo(19.3f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, -2.66f, 1.4f)
                lineTo(13.5f, 14f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-0.9f, 6.67f), radius = 25.0124f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 6f)
                horizontalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18f, 9.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14.25f, 22f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 18.25f)
                verticalLineToRelative(-8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3B148A), 1f to Color(0xFF4B20A0), start = Offset(4.77f, 16f), end = Offset(6.01f, 21.41f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(5f, 18f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(7f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(13f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Video28!!
    }

@Suppress("ObjectPropertyName")
private var _Video28: ImageVector? = null
