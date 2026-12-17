package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Radiation: ImageVector
    get() {
        if (_Radiation != null) {
            return _Radiation!!
        }
        _Radiation = ImageVector.Builder(
            name = "Radiation",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(446.2f, 34.5f)
                curveToRelative(-14.2f, -10.1f, -33.5f, -4.6f, -42.2f, 10.5f)
                lineTo(331.6f, 170.3f)
                curveToRelative(31.3f, 15.8f, 52.8f, 48.3f, 52.8f, 85.7f)
                lineToRelative(144f, 0f)
                curveToRelative(17.7f, 0f, 32.2f, -14.4f, 30.1f, -31.9f)
                curveToRelative(-9.1f, -78.1f, -51.4f, -146.1f, -112.3f, -189.6f)
                close()
                moveTo(172.7f, 44.9f)
                curveTo(164f, 29.8f, 144.7f, 24.3f, 130.5f, 34.5f)
                curveTo(69.6f, 77.9f, 27.3f, 145.9f, 18.2f, 224.1f)
                curveTo(16.1f, 241.6f, 30.7f, 256f, 48.3f, 256f)
                lineToRelative(144f, 0f)
                curveToRelative(0f, -37.5f, 21.5f, -69.9f, 52.8f, -85.7f)
                lineTo(172.7f, 44.9f)
                close()
                moveToRelative(-9.4f, 416.8f)
                curveToRelative(-8.7f, 15.1f, -3.8f, 34.5f, 12f, 41.8f)
                curveToRelative(34.4f, 15.7f, 72.7f, 24.5f, 113f, 24.5f)
                reflectiveCurveToRelative(78.6f, -8.8f, 113f, -24.5f)
                curveToRelative(15.8f, -7.2f, 20.7f, -26.7f, 12f, -41.8f)
                lineTo(341f, 336.3f)
                curveToRelative(-15.1f, 9.9f, -33.2f, 15.7f, -52.6f, 15.7f)
                reflectiveCurveToRelative(-37.5f, -5.8f, -52.6f, -15.7f)
                lineTo(163.3f, 461.7f)
                close()
                moveTo(288.3f, 304f)
                arcToRelative(48f, 48f, 0f, true, false, -0.7f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0.7f, 96f)
                close()
            }
        }.build()
        return _Radiation!!
    }

@Suppress("ObjectPropertyName")
private var _Radiation: ImageVector? = null
