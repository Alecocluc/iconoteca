package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Crown: ImageVector
    get() {
        if (_Crown != null) {
            return _Crown!!
        }
        _Crown = ImageVector.Builder(
            name = "Crown",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(313f, 87.2f)
                curveToRelative(9.2f, -7.3f, 15f, -18.6f, 15f, -31.2f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                curveToRelative(0f, 12.6f, 5.9f, 23.9f, 15f, 31.2f)
                lineTo(194.6f, 194.8f)
                curveToRelative(-10f, 15.7f, -31.3f, 19.6f, -46.2f, 8.4f)
                lineTo(88.9f, 158.7f)
                curveToRelative(4.5f, -6.4f, 7.1f, -14.3f, 7.1f, -22.7f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                curveToRelative(0f, 21.8f, 17.5f, 39.6f, 39.2f, 40f)
                lineTo(87.8f, 393.5f)
                curveToRelative(4.7f, 31.3f, 31.6f, 54.5f, 63.3f, 54.5f)
                lineToRelative(273.8f, 0f)
                curveToRelative(31.7f, 0f, 58.6f, -23.2f, 63.3f, -54.5f)
                lineTo(520.8f, 176f)
                curveToRelative(21.7f, -0.4f, 39.2f, -18.2f, 39.2f, -40f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                reflectiveCurveToRelative(-40f, 17.9f, -40f, 40f)
                curveToRelative(0f, 8.4f, 2.6f, 16.3f, 7.1f, 22.7f)
                lineToRelative(-59.4f, 44.6f)
                curveToRelative(-14.9f, 11.2f, -36.2f, 7.3f, -46.2f, -8.4f)
                lineTo(313f, 87.2f)
                close()
            }
        }.build()
        return _Crown!!
    }

@Suppress("ObjectPropertyName")
private var _Crown: ImageVector? = null
