package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.People20: ImageVector
    get() {
        if (_People20 != null) {
            return _People20!!
        }
        _People20 = ImageVector.Builder(
            name = "People20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(12.4f, 11.6f), end = Offset(14f, 16.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 12.5f)
                curveToRelative(0f, -0.83f, 0.68f, -1.5f, 1.52f, -1.5f)
                horizontalLineToRelative(4.96f)
                curveToRelative(0.84f, 0f, 1.52f, 0.67f, 1.52f, 1.5f)
                curveToRelative(0f, 0f, 0f, 3f, -4f, 3f)
                reflectiveCurveToRelative(-4f, -3f, -4f, -3f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.39f to Color(0xFF3B148A), 1f to Color(0x003B148A), center = Offset(9.4928f, 13.2582f), radius = 5.3056f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(10.5f, 12.5f)
                curveToRelative(0f, -0.83f, 0.68f, -1.5f, 1.52f, -1.5f)
                horizontalLineToRelative(4.96f)
                curveToRelative(0.84f, 0f, 1.52f, 0.67f, 1.52f, 1.5f)
                curveToRelative(0f, 0f, 0f, 3f, -4f, 3f)
                reflectiveCurveToRelative(-4f, -3f, -4f, -3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(4f, 11.8f), end = Offset(6.15f, 17.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.5f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                reflectiveCurveToRelative(0f, 4f, -5.25f, 4f)
                reflectiveCurveToRelative(-5.25f, -4f, -5.25f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(6.75f, 10.29f), end = Offset(9.79f, 20.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.5f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                reflectiveCurveToRelative(0f, 4f, -5.25f, 4f)
                reflectiveCurveToRelative(-5.25f, -4f, -5.25f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(13.19f, 5.66f), end = Offset(15.74f, 9.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(5.05f, 4.36f), end = Offset(8.36f, 9.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 10f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
            }
        }.build()
        return _People20!!
    }

@Suppress("ObjectPropertyName")
private var _People20: ImageVector? = null
