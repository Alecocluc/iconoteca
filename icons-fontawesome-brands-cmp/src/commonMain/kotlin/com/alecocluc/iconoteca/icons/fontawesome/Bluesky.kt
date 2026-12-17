package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Bluesky: ImageVector
    get() {
        if (_Bluesky != null) {
            return _Bluesky!!
        }
        _Bluesky = ImageVector.Builder(
            name = "Bluesky",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(407.8f, 294.7f)
                curveToRelative(-3.3f, -0.4f, -6.7f, -0.8f, -10f, -1.3f)
                curveToRelative(3.4f, 0.4f, 6.7f, 0.9f, 10f, 1.3f)
                close()
                moveTo(288f, 227.1f)
                curveTo(261.9f, 176.4f, 190.9f, 81.9f, 124.9f, 35.3f)
                curveTo(61.6f, -9.4f, 37.5f, -1.7f, 21.6f, 5.5f)
                curveTo(3.3f, 13.8f, 0f, 41.9f, 0f, 58.4f)
                reflectiveCurveTo(9.1f, 194f, 15f, 213.9f)
                curveToRelative(19.5f, 65.7f, 89.1f, 87.9f, 153.2f, 80.7f)
                curveToRelative(3.3f, -0.5f, 6.6f, -0.9f, 10f, -1.4f)
                curveToRelative(-3.3f, 0.5f, -6.6f, 1f, -10f, 1.4f)
                curveToRelative(-93.9f, 14f, -177.3f, 48.2f, -67.9f, 169.9f)
                curveToRelative(120.3f, 124.6f, 164.8f, -26.7f, 187.7f, -103.4f)
                curveToRelative(22.9f, 76.7f, 49.2f, 222.5f, 185.6f, 103.4f)
                curveToRelative(102.4f, -103.4f, 28.1f, -156f, -65.8f, -169.9f)
                curveToRelative(-3.3f, -0.4f, -6.7f, -0.8f, -10f, -1.3f)
                curveToRelative(3.4f, 0.4f, 6.7f, 0.9f, 10f, 1.3f)
                curveToRelative(64.1f, 7.1f, 133.6f, -15.1f, 153.2f, -80.7f)
                curveToRelative(5.9f, -19.9f, 15f, -138.9f, 15f, -155.5f)
                reflectiveCurveToRelative(-3.3f, -44.7f, -21.6f, -52.9f)
                curveToRelative(-15.8f, -7.1f, -40f, -14.9f, -103.2f, 29.8f)
                curveToRelative(-66.1f, 46.6f, -137.1f, 141.1f, -163.2f, 191.8f)
                close()
            }
        }.build()
        return _Bluesky!!
    }

@Suppress("ObjectPropertyName")
private var _Bluesky: ImageVector? = null
