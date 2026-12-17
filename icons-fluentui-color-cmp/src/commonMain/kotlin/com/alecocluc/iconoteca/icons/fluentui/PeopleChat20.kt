package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleChat20: ImageVector
    get() {
        if (_PeopleChat20 != null) {
            return _PeopleChat20!!
        }
        _PeopleChat20 = ImageVector.Builder(
            name = "PeopleChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(4f, 10.8f), end = Offset(6.15f, 16.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.5f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                reflectiveCurveToRelative(0f, 4f, -5.25f, 4f)
                reflectiveCurveToRelative(-5.25f, -4f, -5.25f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(6.75f, 9.29f), end = Offset(9.79f, 19.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.5f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                reflectiveCurveToRelative(0f, 4f, -5.25f, 4f)
                reflectiveCurveToRelative(-5.25f, -4f, -5.25f, -4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 0.33f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(12.5f, 14.5f), radius = 4.9244f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(1.5f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                reflectiveCurveToRelative(0f, 4f, -5.25f, 4f)
                reflectiveCurveToRelative(-5.25f, -4f, -5.25f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(13.19f, 4.66f), end = Offset(15.74f, 8.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(5.05f, 3.36f), end = Offset(8.36f, 8.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 9f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(10.32f, 11.69f), end = Offset(18.18f, 25.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.68f, 3.94f)
                lineToRelative(-1.8f, 0.54f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.5f, -0.5f)
                lineToRelative(0.54f, -1.8f)
                arcTo(4.5f, 4.5f, 0f, true, true, 19f, 14.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(12.44f, 13.05f), end = Offset(12.74f, 16.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PeopleChat20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat20: ImageVector? = null
