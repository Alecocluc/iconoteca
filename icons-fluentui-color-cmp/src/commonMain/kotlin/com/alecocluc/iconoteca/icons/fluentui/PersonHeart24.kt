package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonHeart24: ImageVector
    get() {
        if (_PersonHeart24 != null) {
            return _PersonHeart24!!
        }
        _PersonHeart24 = ImageVector.Builder(
            name = "PersonHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.81f, 15.06f), end = Offset(8.39f, 23.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 14f)
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(15.94f, 20.93f, 13.42f, 22f, 10f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(10f, 13.05f), end = Offset(13.62f, 26.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 14f)
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(15.94f, 20.93f, 13.42f, 22f, 10f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.44f to Color(0xFF30116E), 0.72f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(16.5f, 19f), radius = 8.4392f, tileMode = TileMode.Clamp),
                fillAlpha = 0.25f,
            ) {
                moveTo(15.75f, 14f)
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(15.94f, 20.93f, 13.42f, 22f, 10f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7.38f, 3.33f), end = Offset(12.47f, 11.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFC92CB), 1f to Color(0xFFD7257D), start = Offset(12.41f, 13.11f), end = Offset(19.25f, 24.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.04f, 23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.22f)
                lineToRelative(-4.4f, -4.41f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 4.9f, -4.9f)
                lineToRelative(0.03f, 0.03f)
                lineToRelative(0.04f, -0.03f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 4.9f, 4.9f)
                lineToRelative(-4.4f, 4.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0.23f)
                close()
            }
        }.build()
        return _PersonHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart24: ImageVector? = null
