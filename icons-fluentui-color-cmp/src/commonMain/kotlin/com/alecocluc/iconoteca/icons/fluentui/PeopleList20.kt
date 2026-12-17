package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleList20: ImageVector
    get() {
        if (_PeopleList20 != null) {
            return _PeopleList20!!
        }
        _PeopleList20 = ImageVector.Builder(
            name = "PeopleList20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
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
                fill = Brush.linearGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), start = Offset(14.5f, 14.5f), end = Offset(8.5f, 14.5f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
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
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(13.21f, 10f), end = Offset(16.66f, 18.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(9.5f, 8.5f), end = Offset(17f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PeopleList20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList20: ImageVector? = null
