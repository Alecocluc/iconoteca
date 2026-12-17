package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Niri: ImageVector
    get() {
        if (_Niri != null) {
            return _Niri!!
        }
        _Niri = ImageVector.Builder(
            name = "Niri",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.23881f, 21.91267f)
                curveToRelative(0f, 1.04353f, -0.5217f, 2.08705f, -4.17383f, 2.08705f)
                curveToRelative(-3.65226f, 0f, -4.17395f, -1.04365f, -4.17395f, -2.08705f)
                curveToRelative(0f, -1.56521f, 1.04352f, -2.6086f, 4.17395f, -2.6086f)
                reflectiveCurveToRelative(4.17383f, 1.04339f, 4.17383f, 2.6086f)
                close()
                moveTo(7.89103f, -0.00038f)
                curveToRelative(2.08691f, 0f, 10.43483f, 6.26087f, 10.43483f, 11.47835f)
                curveToRelative(0f, 3.52136f, -1.65048f, 5.06209f, -3.09492f, 5.73623f)
                curveToRelative(-1.09417f, 0.5108f, -1.39726f, -0.17027f, -0.78877f, -1.21866f)
                curveToRelative(0.409f, -0.7044f, 0.75325f, -1.55688f, 0.75325f, -2.43065f)
                curveToRelative(0f, -1.56522f, -0.52182f, -2.60874f, -1.56522f, -3.65214f)
                curveToRelative(-1.04352f, -1.04352f, -2.38385f, -1.56521f, -3.13043f, -1.56521f)
                curveToRelative(-1.04353f, 0f, -1.56522f, 3.06697f, -1.56522f, 4.69565f)
                curveToRelative(0f, 1.29764f, 0.3872f, 2.4663f, 0.77658f, 3.31301f)
                curveToRelative(0.3672f, 0.79877f, 0.05988f, 1.34726f, -0.76363f, 1.04442f)
                curveToRelative(-0.89954f, -0.33079f, -1.97832f, -0.98377f, -2.6217f, -2.27064f)
                curveToRelative(-1.04351f, -2.08679f, -0.52182f, -5.09017f, -0.52182f, -7.82597f)
                curveToRelative(0f, -4.17395f, 0f, -7.30426f, 2.08705f, -7.30426f)
                close()
            }
        }.build()
        return _Niri!!
    }

@Suppress("ObjectPropertyName")
private var _Niri: ImageVector? = null
