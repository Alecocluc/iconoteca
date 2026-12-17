package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.People24: ImageVector
    get() {
        if (_People24 != null) {
            return _People24!!
        }
        _People24 = ImageVector.Builder(
            name = "People24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(14.38f, 14.73f), end = Offset(16.3f, 20.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 19.5f)
                curveToRelative(-0.73f, 0f, -1.36f, -0.07f, -1.89f, -0.2f)
                curveTo(12f, 18.6f, 12f, 16.2f, 12f, 16.2f)
                curveToRelative(0f, -1.21f, 0.99f, -2.2f, 2.2f, -2.2f)
                horizontalLineToRelative(5.61f)
                curveToRelative(1.21f, 0f, 2.19f, 0.99f, 2.19f, 2.2f)
                curveToRelative(0f, 0f, 0f, 2.87f, -4.07f, 3.26f)
                curveToRelative(-0.29f, 0.03f, -0.6f, 0.04f, -0.93f, 0.04f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.39f to Color(0xFF3B148A), 1f to Color(0x003B148A), center = Offset(10.73f, 16.75f), radius = 6.6299f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(17f, 19.5f)
                curveToRelative(-0.73f, 0f, -1.36f, -0.07f, -1.89f, -0.2f)
                curveTo(12f, 18.6f, 12f, 16.2f, 12f, 16.2f)
                curveToRelative(0f, -1.21f, 0.99f, -2.2f, 2.2f, -2.2f)
                horizontalLineToRelative(5.61f)
                curveToRelative(1.21f, 0f, 2.19f, 0.99f, 2.19f, 2.2f)
                curveToRelative(0f, 0f, 0f, 2.87f, -4.07f, 3.26f)
                curveToRelative(-0.29f, 0.03f, -0.6f, 0.04f, -0.93f, 0.04f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(4.85f, 14.93f), end = Offset(7.41f, 21.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.25f, 14f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.25f)
                reflectiveCurveTo(2f, 21f, 8f, 21f)
                reflectiveCurveToRelative(6f, -4.5f, 6f, -4.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(8f, 13.17f), end = Offset(11.61f, 24.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.25f, 14f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.25f)
                reflectiveCurveTo(2f, 21f, 8f, 21f)
                reflectiveCurveToRelative(6f, -4.5f, 6f, -4.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(15.43f, 6.8f), end = Offset(18.48f, 11.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(5.9f, 5.06f), end = Offset(9.98f, 11.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 12f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
        }.build()
        return _People24!!
    }

@Suppress("ObjectPropertyName")
private var _People24: ImageVector? = null
