package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LocationRipple20: ImageVector
    get() {
        if (_LocationRipple20 != null) {
            return _LocationRipple20!!
        }
        _LocationRipple20 = ImageVector.Builder(
            name = "LocationRipple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF7B7BFF), 0.5f to Color(0xFFA3A3FF), 1f to Color(0xFFCEB0FF), center = Offset(9.5f, 15f), radius = 11.1803f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 16f)
                curveToRelative(0f, 2f, -3.5f, 3f, -7f, 3f)
                reflectiveCurveToRelative(-7f, -1f, -7f, -3f)
                reflectiveCurveToRelative(3.5f, -3f, 7f, -3f)
                reflectiveCurveToRelative(7f, 1f, 7f, 3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1.38f, -2f), end = Offset(11.37f, 13.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                curveToRelative(0f, 1.47f, 0.84f, 3f, 1.8f, 4.3f)
                arcToRelative(23.9f, 23.9f, 0f, false, false, 2.95f, 3.21f)
                curveToRelative(0.71f, 0.66f, 1.79f, 0.66f, 2.5f, 0f)
                curveToRelative(0.8f, -0.72f, 1.96f, -1.89f, 2.94f, -3.2f)
                curveTo(15.16f, 11f, 16f, 9.47f, 16f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(8.23f, 8.18f), end = Offset(10.31f, 10.34f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _LocationRipple20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple20: ImageVector? = null
