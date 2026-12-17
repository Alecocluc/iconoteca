package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleAdd28: ImageVector
    get() {
        if (_PeopleAdd28 != null) {
            return _PeopleAdd28!!
        }
        _PeopleAdd28 = ImageVector.Builder(
            name = "PeopleAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(5.57f, 16.06f), end = Offset(8.29f, 24.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                reflectiveCurveTo(17f, 23f, 9.5f, 23f)
                reflectiveCurveTo(2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(9.5f, 14.05f), end = Offset(13.33f, 27.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                reflectiveCurveTo(17f, 23f, 9.5f, 23f)
                reflectiveCurveTo(2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 0.27f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(18f, 20.5f), radius = 6.7082f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                reflectiveCurveTo(17f, 23f, 9.5f, 23f)
                reflectiveCurveTo(2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(18.16f, 6.93f), end = Offset(21.73f, 12.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.5f, 9.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(7.14f, 5.2f), end = Offset(11.73f, 12.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 13f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(14.46f, 16.44f), end = Offset(23.44f, 25.76f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFFFFFFFF)),
            ) {
                moveTo(20.5f, 16f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(21f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(20f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _PeopleAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleAdd28: ImageVector? = null
