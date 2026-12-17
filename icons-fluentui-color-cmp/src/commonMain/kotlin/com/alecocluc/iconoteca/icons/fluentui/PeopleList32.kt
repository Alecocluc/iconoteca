package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleList32: ImageVector
    get() {
        if (_PeopleList32 != null) {
            return _PeopleList32!!
        }
        _PeopleList32 = ImageVector.Builder(
            name = "PeopleList32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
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
                fill = Brush.linearGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), start = Offset(21f, 23f), end = Offset(13f, 23f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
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
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(20.36f, 16f), end = Offset(25.46f, 29.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 18f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(11.5f, 11f), end = Offset(26.26f, 29.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-1f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _PeopleList32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList32: ImageVector? = null
