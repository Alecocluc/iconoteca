package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Paw: ImageVector
    get() {
        if (_Paw != null) {
            return _Paw!!
        }
        _Paw = ImageVector.Builder(
            name = "Paw",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.5f, 92.9f)
                curveToRelative(14.3f, 42.9f, -0.3f, 86.2f, -32.6f, 96.8f)
                reflectiveCurveToRelative(-70.1f, -15.6f, -84.4f, -58.5f)
                reflectiveCurveToRelative(0.3f, -86.2f, 32.6f, -96.8f)
                reflectiveCurveToRelative(70.1f, 15.6f, 84.4f, 58.5f)
                close()
                moveTo(100.4f, 198.6f)
                curveToRelative(18.9f, 32.4f, 14.3f, 70.1f, -10.2f, 84.1f)
                reflectiveCurveToRelative(-59.7f, -0.9f, -78.5f, -33.3f)
                reflectiveCurveToRelative(-14.3f, -70.1f, 10.2f, -84.1f)
                reflectiveCurveToRelative(59.7f, 0.9f, 78.5f, 33.3f)
                close()
                moveTo(69.2f, 401.2f)
                curveTo(121.6f, 259.9f, 214.7f, 224f, 256f, 224f)
                reflectiveCurveToRelative(134.4f, 35.9f, 186.8f, 177.2f)
                curveToRelative(3.6f, 9.7f, 5.2f, 20.1f, 5.2f, 30.5f)
                lineToRelative(0f, 1.6f)
                curveToRelative(0f, 25.8f, -20.9f, 46.7f, -46.7f, 46.7f)
                curveToRelative(-11.5f, 0f, -22.9f, -1.4f, -34f, -4.2f)
                lineToRelative(-88f, -22f)
                curveToRelative(-15.3f, -3.8f, -31.3f, -3.8f, -46.6f, 0f)
                lineToRelative(-88f, 22f)
                curveToRelative(-11.1f, 2.8f, -22.5f, 4.2f, -34f, 4.2f)
                curveToRelative(-25.8f, 0f, -46.7f, -20.9f, -46.7f, -46.7f)
                lineToRelative(0f, -1.6f)
                curveToRelative(0f, -10.4f, 1.6f, -20.8f, 5.2f, -30.5f)
                close()
                moveTo(421.8f, 282.7f)
                curveToRelative(-24.5f, -14f, -29.1f, -51.7f, -10.2f, -84.1f)
                reflectiveCurveToRelative(54f, -47.3f, 78.5f, -33.3f)
                reflectiveCurveToRelative(29.1f, 51.7f, 10.2f, 84.1f)
                reflectiveCurveToRelative(-54f, 47.3f, -78.5f, 33.3f)
                close()
                moveTo(310.1f, 189.7f)
                curveToRelative(-32.3f, -10.6f, -46.9f, -53.9f, -32.6f, -96.8f)
                reflectiveCurveToRelative(52.1f, -69.1f, 84.4f, -58.5f)
                reflectiveCurveToRelative(46.9f, 53.9f, 32.6f, 96.8f)
                reflectiveCurveToRelative(-52.1f, 69.1f, -84.4f, 58.5f)
                close()
            }
        }.build()
        return _Paw!!
    }

@Suppress("ObjectPropertyName")
private var _Paw: ImageVector? = null
