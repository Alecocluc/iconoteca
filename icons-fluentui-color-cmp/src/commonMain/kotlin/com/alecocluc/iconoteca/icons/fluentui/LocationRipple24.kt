package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LocationRipple24: ImageVector
    get() {
        if (_LocationRipple24 != null) {
            return _LocationRipple24!!
        }
        _LocationRipple24 = ImageVector.Builder(
            name = "LocationRipple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF7B7BFF), 0.5f to Color(0xFFA3A3FF), 1f to Color(0xFFCEB0FF), center = Offset(11.3596f, 17.6699f), radius = 14.3921f, tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 19f)
                curveToRelative(0f, 2.5f, -4.03f, 4f, -9f, 4f)
                reflectiveCurveToRelative(-9f, -1.5f, -9f, -4f)
                curveToRelative(0f, -2.4f, 4.03f, -4f, 9f, -4f)
                reflectiveCurveToRelative(9f, 1.5f, 9f, 4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1.22f, -2.86f), end = Offset(13.2f, 16.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -7.5f, 7.5f)
                curveToRelative(0f, 1.93f, 1.06f, 3.8f, 2.27f, 5.32f)
                arcToRelative(24.49f, 24.49f, 0f, false, false, 3.65f, 3.62f)
                curveToRelative(0.93f, 0.75f, 2.23f, 0.75f, 3.16f, 0f)
                curveToRelative(0.97f, -0.8f, 2.43f, -2.09f, 3.65f, -3.62f)
                curveToRelative(1.2f, -1.52f, 2.27f, -3.39f, 2.27f, -5.32f)
                arcTo(7.5f, 7.5f, 0f, false, false, 12f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(9.79f, 9.72f), end = Offset(12.39f, 12.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
        }.build()
        return _LocationRipple24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple24: ImageVector? = null
