package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GitAlt: ImageVector
    get() {
        if (_GitAlt != null) {
            return _GitAlt!!
        }
        _GitAlt = ImageVector.Builder(
            name = "GitAlt",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(439.6f, 236.1f)
                lineTo(244f, 40.5f)
                curveTo(238.6f, 35f, 231.2f, 32f, 223.6f, 32f)
                reflectiveCurveToRelative(-15f, 3f, -20.4f, 8.4f)
                lineToRelative(-40.7f, 40.6f)
                lineToRelative(51.5f, 51.5f)
                curveToRelative(27.1f, -9.1f, 52.7f, 16.8f, 43.4f, 43.7f)
                lineToRelative(49.7f, 49.7f)
                curveToRelative(34.2f, -11.8f, 61.2f, 31f, 35.5f, 56.7f)
                curveToRelative(-26.5f, 26.5f, -70.2f, -2.9f, -56f, -37.3f)
                lineToRelative(-46.3f, -46.3f)
                lineToRelative(0f, 121.9f)
                curveToRelative(25.3f, 12.5f, 22.3f, 41.8f, 9.1f, 55f)
                curveToRelative(-6.4f, 6.4f, -15.2f, 10.1f, -24.3f, 10.1f)
                reflectiveCurveToRelative(-17.8f, -3.6f, -24.3f, -10.1f)
                curveToRelative(-17.6f, -17.6f, -11.1f, -46.9f, 11.2f, -56f)
                lineToRelative(0f, -123f)
                curveToRelative(-20.8f, -8.5f, -24.6f, -30.7f, -18.6f, -45f)
                lineTo(142.6f, 101f)
                lineTo(8.5f, 235.1f)
                curveTo(3f, 240.6f, 0f, 247.9f, 0f, 255.5f)
                reflectiveCurveToRelative(3f, 15f, 8.5f, 20.4f)
                lineTo(204.1f, 471.6f)
                curveToRelative(5.4f, 5.4f, 12.7f, 8.4f, 20.4f, 8.4f)
                reflectiveCurveToRelative(15f, -3f, 20.4f, -8.4f)
                lineTo(439.6f, 276.9f)
                curveToRelative(5.4f, -5.4f, 8.4f, -12.8f, 8.4f, -20.4f)
                reflectiveCurveToRelative(-3f, -15f, -8.4f, -20.4f)
                close()
            }
        }.build()
        return _GitAlt!!
    }

@Suppress("ObjectPropertyName")
private var _GitAlt: ImageVector? = null
