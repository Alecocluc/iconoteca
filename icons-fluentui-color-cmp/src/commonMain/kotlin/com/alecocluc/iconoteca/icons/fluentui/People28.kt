package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.People28: ImageVector
    get() {
        if (_People28 != null) {
            return _People28!!
        }
        _People28 = ImageVector.Builder(
            name = "People28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(16.85f, 16.8f), end = Offset(18.79f, 22.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 22f)
                curveToRelative(6f, 0f, 6f, -3.75f, 6f, -3.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-1.25f, 0f, -2.26f, 1f, -2.26f, 2.25f)
                curveToRelative(0f, 0f, 0f, 3.75f, 6f, 3.75f)
                horizontalLineTo(20f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.39f to Color(0xFF3B148A), 1f to Color(0x003B148A), center = Offset(12.47f, 19f), radius = 7.9489f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(20f, 22f)
                curveToRelative(6f, 0f, 6f, -3.75f, 6f, -3.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-1.25f, 0f, -2.26f, 1f, -2.26f, 2.25f)
                curveToRelative(0f, 0f, 0f, 3.75f, 6f, 3.75f)
                horizontalLineTo(20f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(5.57f, 17.06f), end = Offset(8.29f, 25.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 18.25f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                reflectiveCurveTo(17f, 24f, 9.5f, 24f)
                reflectiveCurveTo(2f, 18.75f, 2f, 18.75f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(9.5f, 15.05f), end = Offset(13.33f, 28.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 18.25f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                reflectiveCurveTo(17f, 24f, 9.5f, 24f)
                reflectiveCurveTo(2f, 18.75f, 2f, 18.75f)
                verticalLineToRelative(-0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(18.16f, 7.93f), end = Offset(21.73f, 13.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.5f, 10.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(7.14f, 6.2f), end = Offset(11.73f, 13.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
            }
        }.build()
        return _People28!!
    }

@Suppress("ObjectPropertyName")
private var _People28: ImageVector? = null
