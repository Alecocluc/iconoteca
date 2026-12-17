package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonHeart48: ImageVector
    get() {
        if (_PersonHeart48 != null) {
            return _PersonHeart48!!
        }
        _PersonHeart48 = ImageVector.Builder(
            name = "PersonHeart48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(13.61f, 30.13f), end = Offset(18.78f, 46.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.79f, 44f, 22f, 44f)
                reflectiveCurveToRelative(8.15f, -0.84f, 11.08f, -2.62f)
                curveTo(36.06f, 39.57f, 38f, 36.76f, 38f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(38f, 29.9f, 36.1f, 28f, 33.75f, 28f)
                horizontalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(22f, 26.1f), end = Offset(29.24f, 53.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.79f, 44f, 22f, 44f)
                reflectiveCurveToRelative(8.15f, -0.84f, 11.08f, -2.62f)
                curveTo(36.06f, 39.57f, 38f, 36.76f, 38f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(38f, 29.9f, 36.1f, 28f, 33.75f, 28f)
                horizontalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.44f to Color(0xFF30116E), 0.72f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(33.3339f, 38.6663f), radius = 18.8451f, tileMode = TileMode.Clamp),
                fillAlpha = 0.25f,
            ) {
                moveTo(10.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.79f, 44f, 22f, 44f)
                reflectiveCurveToRelative(8.15f, -0.84f, 11.08f, -2.62f)
                curveTo(36.06f, 39.57f, 38f, 36.76f, 38f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(38f, 29.9f, 36.1f, 28f, 33.75f, 28f)
                horizontalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(16.76f, 6.66f), end = Offset(26.95f, 22.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFC92CB), 1f to Color(0xFFD7257D), start = Offset(24.67f, 26.31f), end = Offset(38.21f, 49.05f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(44.2f, 36f)
                lineToRelative(-9.11f, 9.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.17f, 0f)
                lineTo(23.8f, 36f)
                arcTo(6.5f, 6.5f, 0f, true, true, 33.2f, 27f)
                lineToRelative(0.8f, 0.83f)
                lineToRelative(0.8f, -0.83f)
                arcTo(6.5f, 6.5f, 0f, false, true, 44.2f, 36f)
                close()
            }
        }.build()
        return _PersonHeart48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart48: ImageVector? = null
