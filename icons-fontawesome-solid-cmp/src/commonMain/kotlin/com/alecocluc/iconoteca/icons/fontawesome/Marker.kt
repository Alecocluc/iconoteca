package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Marker: ImageVector
    get() {
        if (_Marker != null) {
            return _Marker!!
        }
        _Marker = ImageVector.Builder(
            name = "Marker",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(408.8f, 0f)
                curveToRelative(-27.4f, 0f, -53.6f, 10.9f, -73f, 30.2f)
                lineTo(318.1f, 48f)
                lineTo(305f, 34.9f)
                curveToRelative(-28.1f, -28.1f, -73.7f, -28.1f, -101.8f, 0f)
                lineTo(103f, 135f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineTo(237.1f, 68.9f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineTo(284.1f, 81.9f)
                lineTo(184f, 182.1f)
                lineTo(329.9f, 328f)
                lineTo(481.8f, 176.2f)
                curveToRelative(19.4f, -19.4f, 30.2f, -45.6f, 30.2f, -73f)
                curveToRelative(0f, -57f, -46.2f, -103.2f, -103.2f, -103.2f)
                close()
                moveTo(102.4f, 263.7f)
                curveToRelative(-49.9f, 49.9f, -83.3f, 114f, -95.5f, 183.5f)
                lineTo(0.4f, 483.8f)
                curveTo(-1f, 491.6f, 1.5f, 499.4f, 7f, 505f)
                reflectiveCurveToRelative(13.4f, 8f, 21.1f, 6.7f)
                lineToRelative(36.7f, -6.5f)
                curveToRelative(69.5f, -12.3f, 133.6f, -45.6f, 183.5f, -95.5f)
                lineTo(296f, 361.9f)
                lineTo(150.1f, 216f)
                lineTo(102.4f, 263.7f)
                close()
            }
        }.build()
        return _Marker!!
    }

@Suppress("ObjectPropertyName")
private var _Marker: ImageVector? = null
