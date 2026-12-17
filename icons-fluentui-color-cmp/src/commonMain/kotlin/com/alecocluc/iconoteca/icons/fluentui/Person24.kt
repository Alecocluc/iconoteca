package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Person24: ImageVector
    get() {
        if (_Person24 != null) {
            return _Person24!!
        }
        _Person24 = ImageVector.Builder(
            name = "Person24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7.81f, 15.06f), end = Offset(10.39f, 23.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(17.94f, 20.93f, 15.42f, 22f, 12f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(12f, 13.05f), end = Offset(15.62f, 26.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(17.94f, 20.93f, 15.42f, 22f, 12f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9.38f, 3.33f), end = Offset(14.47f, 11.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _Person24!!
    }

@Suppress("ObjectPropertyName")
private var _Person24: ImageVector? = null
