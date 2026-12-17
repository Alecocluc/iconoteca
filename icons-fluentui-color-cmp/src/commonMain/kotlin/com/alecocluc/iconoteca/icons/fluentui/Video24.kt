package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Video24: ImageVector
    get() {
        if (_Video24 != null) {
            return _Video24!!
        }
        _Video24 = ImageVector.Builder(
            name = "Video24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.08f to Color(0xFFF08AF4), 0.39f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(17f, 3f), radius = 19.1638f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(11f, 12f)
                lineToRelative(8.26f, -5.7f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.52f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                lineTo(11f, 12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), start = Offset(14.06f, 12f), end = Offset(21.99f, 11.77f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveToRelative(11f, 12f)
                lineToRelative(8.26f, -5.7f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.52f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                lineTo(11f, 12f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-0.3644f, 5.5857f), radius = 21.0535f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8.25f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(6.5f)
                curveTo(13.55f, 5f, 15f, 6.46f, 15f, 8.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3B148A), 1f to Color(0xFF4B20A0), start = Offset(3.8f, 13f), end = Offset(5.15f, 18.34f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(4f, 15f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(6f, 14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(11f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Video24!!
    }

@Suppress("ObjectPropertyName")
private var _Video24: ImageVector? = null
