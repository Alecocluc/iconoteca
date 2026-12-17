package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleChat32: ImageVector
    get() {
        if (_PeopleChat32 != null) {
            return _PeopleChat32!!
        }
        _PeopleChat32 = ImageVector.Builder(
            name = "PeopleChat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(6.04f, 18.2f), end = Offset(9.09f, 27.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 17f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 26f, 10.5f, 26f)
                reflectiveCurveToRelative(8.5f, -5.85f, 8.5f, -5.85f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(10.5f, 15.93f), end = Offset(14.78f, 31.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 17f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 26f, 10.5f, 26f)
                reflectiveCurveToRelative(8.5f, -5.85f, 8.5f, -5.85f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 0.27f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(21f, 22.5f), radius = 8.7321f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(5f, 17f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 26f, 10.5f, 26f)
                reflectiveCurveToRelative(8.5f, -5.85f, 8.5f, -5.85f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(20.9f, 8.06f), end = Offset(24.98f, 14.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23f, 15f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(7.62f, 5.46f), end = Offset(13.22f, 14.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 15f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(16.04f, 19.31f), end = Offset(29.14f, 41.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30.5f, 24f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -11f, 6.63f)
                lineToRelative(-3.37f, 0.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.61f, -0.6f)
                lineToRelative(0.85f, -3.38f)
                arcTo(7.5f, 7.5f, 0f, true, true, 30.5f, 24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(20.11f, 22.08f), end = Offset(20.6f, 26.97f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.25f, 22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(-0.75f, 3.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _PeopleChat32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat32: ImageVector? = null
