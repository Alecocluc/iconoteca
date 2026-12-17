package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LocationRipple16: ImageVector
    get() {
        if (_LocationRipple16 != null) {
            return _LocationRipple16!!
        }
        _LocationRipple16 = ImageVector.Builder(
            name = "LocationRipple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF7B7BFF), 0.5f to Color(0xFFA3A3FF), 1f to Color(0xFFCEB0FF), center = Offset(7.57f, 11.67f), radius = 9.5747f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 12.5f)
                curveTo(14f, 14f, 11.31f, 15f, 8f, 15f)
                reflectiveCurveToRelative(-6f, -1f, -6f, -2.5f)
                reflectiveCurveTo(4.69f, 10f, 8f, 10f)
                reflectiveCurveToRelative(6f, 1f, 6f, 2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.81f, -2.29f), end = Offset(8.97f, 10.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                curveToRelative(0f, 1.14f, 0.65f, 2.35f, 1.4f, 3.37f)
                arcTo(19.79f, 19.79f, 0f, false, false, 6.73f, 12f)
                curveToRelative(0.71f, 0.68f, 1.8f, 0.68f, 2.52f, 0f)
                curveToRelative(0.67f, -0.63f, 1.59f, -1.57f, 2.35f, -2.62f)
                curveTo(12.35f, 8.35f, 13f, 7.14f, 13f, 6f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(6.67f, 6.13f), end = Offset(8.24f, 7.76f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _LocationRipple16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple16: ImageVector? = null
