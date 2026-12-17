package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Video48: ImageVector
    get() {
        if (_Video48 != null) {
            return _Video48!!
        }
        _Video48 = ImageVector.Builder(
            name = "Video48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.08f to Color(0xFFF08AF4), 0.39f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(33.6347f, 8.6182f), radius = 33.2683f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(22.5f, 24f)
                lineToRelative(16.23f, -11.33f)
                arcTo(3.35f, 3.35f, 0f, false, true, 44f, 15.42f)
                verticalLineToRelative(17.16f)
                curveToRelative(0f, 2.7f, -3.05f, 4.3f, -5.27f, 2.75f)
                lineTo(22.5f, 24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF312A9A), 1f to Color(0x00312A9A), start = Offset(27.53f, 24f), end = Offset(43.98f, 23.41f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveToRelative(22.5f, 24f)
                lineToRelative(16.23f, -11.33f)
                arcTo(3.35f, 3.35f, 0f, false, true, 44f, 15.42f)
                verticalLineToRelative(17.16f)
                curveToRelative(0f, 2.7f, -3.05f, 4.3f, -5.27f, 2.75f)
                lineTo(22.5f, 24f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.34f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(-0.909f, 11.1697f), radius = 42.932f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 16.25f)
                curveTo(4f, 12.8f, 6.8f, 10f, 10.25f, 10f)
                horizontalLineToRelative(14.5f)
                curveTo(28.2f, 10f, 31f, 12.8f, 31f, 16.25f)
                verticalLineToRelative(15.5f)
                curveTo(31f, 35.2f, 28.2f, 38f, 24.75f, 38f)
                horizontalLineToRelative(-14.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 31.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3B148A), 1f to Color(0xFF4B20A0), start = Offset(7.59f, 26f), end = Offset(10.31f, 36.69f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(8f, 30f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(12f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(12.03f, 28f)
                curveToRelative(-1.12f, 0f, -2.03f, 0.92f, -2.03f, 2.06f)
                curveToRelative(0f, 1.14f, 0.9f, 2.06f, 2.03f, 2.06f)
                horizontalLineToRelative(4.05f)
                curveToRelative(1.12f, 0f, 2.02f, -0.92f, 2.02f, -2.06f)
                curveToRelative(0f, -1.14f, -0.9f, -2.06f, -2.02f, -2.06f)
                horizontalLineToRelative(-4.05f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFBABAFF)),
            ) {
                moveTo(21.97f, 32.12f)
                curveToRelative(1.12f, 0f, 2.03f, -0.92f, 2.03f, -2.06f)
                curveToRelative(0f, -1.14f, -0.9f, -2.06f, -2.03f, -2.06f)
                curveToRelative(-1.11f, 0f, -2.02f, 0.92f, -2.02f, 2.06f)
                curveToRelative(0f, 1.14f, 0.9f, 2.06f, 2.02f, 2.06f)
                close()
            }
        }.build()
        return _Video48!!
    }

@Suppress("ObjectPropertyName")
private var _Video48: ImageVector? = null
