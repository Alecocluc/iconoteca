package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.People32: ImageVector
    get() {
        if (_People32 != null) {
            return _People32!!
        }
        _People32 = ImageVector.Builder(
            name = "People32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(19.33f, 18.93f), end = Offset(21.59f, 26.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27.6f, 18f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 2.4f, 2.4f)
                reflectiveCurveToRelative(0f, 4.6f, -7f, 4.6f)
                reflectiveCurveToRelative(-7f, -4.6f, -7f, -4.6f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 2.4f, -2.4f)
                horizontalLineToRelative(9.2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.39f to Color(0xFF3B148A), 1f to Color(0x003B148A), center = Offset(14.23f, 21.5f), radius = 9.2679f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(27.6f, 18f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 2.4f, 2.4f)
                reflectiveCurveToRelative(0f, 4.6f, -7f, 4.6f)
                reflectiveCurveToRelative(-7f, -4.6f, -7f, -4.6f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 2.4f, -2.4f)
                horizontalLineToRelative(9.2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(6.04f, 19.2f), end = Offset(9.09f, 28.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 27f, 10.5f, 27f)
                reflectiveCurveToRelative(8.5f, -5.85f, 8.5f, -5.85f)
                verticalLineTo(21f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(10.5f, 16.93f), end = Offset(14.78f, 32.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 27f, 10.5f, 27f)
                reflectiveCurveToRelative(8.5f, -5.85f, 8.5f, -5.85f)
                verticalLineTo(21f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(20.9f, 9.06f), end = Offset(24.98f, 15.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23f, 16f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(7.62f, 6.46f), end = Offset(13.22f, 15.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 16f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
            }
        }.build()
        return _People32!!
    }

@Suppress("ObjectPropertyName")
private var _People32: ImageVector? = null
