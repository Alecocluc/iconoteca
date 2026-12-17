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

public val FluentIcons.Color.PersonAdd28: ImageVector
    get() {
        if (_PersonAdd28 != null) {
            return _PersonAdd28!!
        }
        _PersonAdd28 = ImageVector.Builder(
            name = "PersonAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.76f, 17.33f), end = Offset(9.99f, 27.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(22f, 23.3f, 17.79f, 26f, 12f, 26f)
                reflectiveCurveTo(2f, 23.43f, 2f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(12f, 14.81f), end = Offset(16.52f, 31.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(22f, 23.3f, 17.79f, 26f, 12f, 26f)
                reflectiveCurveTo(2f, 23.43f, 2f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.49f to Color(0xFF30116E), 0.91f to Color(0x0030116E), center = Offset(20.5f, 20.5f), radius = 12f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(19f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(22f, 23.3f, 17.79f, 26f, 12f, 26f)
                reflectiveCurveTo(2f, 23.43f, 2f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(8.85f, 3.6f), end = Offset(14.97f, 13.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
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
        return _PersonAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAdd28: ImageVector? = null
