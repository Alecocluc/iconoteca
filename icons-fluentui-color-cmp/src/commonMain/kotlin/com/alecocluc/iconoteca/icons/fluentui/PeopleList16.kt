package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleList16: ImageVector
    get() {
        if (_PeopleList16 != null) {
            return _PeopleList16!!
        }
        _PeopleList16 = ImageVector.Builder(
            name = "PeopleList16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(3.4f, 9.6f), end = Offset(5f, 14.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 10.5f)
                curveTo(9.5f, 9.67f, 8.83f, 9f, 8f, 9f)
                horizontalLineTo(3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.07f)
                reflectiveCurveToRelative(0f, 2.93f, 4f, 2.93f)
                curveToRelative(3.81f, 0f, 4f, -2.66f, 4f, -2.9f)
                verticalLineToRelative(-0.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(5.5f, 8.46f), end = Offset(7.75f, 15.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 10.5f)
                curveTo(9.5f, 9.67f, 8.83f, 9f, 8f, 9f)
                horizontalLineTo(3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.07f)
                reflectiveCurveToRelative(0f, 2.93f, 4f, 2.93f)
                curveToRelative(3.81f, 0f, 4f, -2.66f, 4f, -2.9f)
                verticalLineToRelative(-0.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(10.45f, 4.53f), end = Offset(12.49f, 7.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(4.19f, 3.66f), end = Offset(6.74f, 7.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(10.21f, 7f), end = Offset(13.66f, 15.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(6.5f, 5.5f), end = Offset(14f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 9f)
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
        return _PeopleList16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList16: ImageVector? = null
