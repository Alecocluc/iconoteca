package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vectary: ImageVector
    get() {
        if (_Vectary != null) {
            return _Vectary!!
        }
        _Vectary = ImageVector.Builder(
            name = "Vectary",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.1797f, 2.3184f)
                arcToRelative(6.6198f, 6.6198f, 0f, false, false, -0.2734f, 0.0117f)
                curveToRelative(-0.628f, 0.017f, -1.2937f, 0.412f, -1.6094f, 0.955f)
                curveToRelative(-0.3423f, 0.5267f, -0.395f, 1.3011f, -0.127f, 1.8692f)
                lineToRelative(4.2715f, 9.668f)
                curveToRelative(0.2394f, 0.5807f, 0.845f, 1.0623f, 1.4649f, 1.164f)
                curveToRelative(0.614f, 0.1323f, 1.3555f, -0.0942f, 1.791f, -0.5468f)
                curveToRelative(1.0385f, -1.0052f, 1.8471f, -2.4642f, 2.1425f, -4.0215f)
                curveToRelative(0.2956f, -1.5574f, 0.0788f, -3.2117f, -0.5195f, -4.5274f)
                curveToRelative(-0.5696f, -1.3282f, -1.6479f, -2.603f, -2.998f, -3.4336f)
                curveToRelative(-1.2658f, -0.7785f, -2.7708f, -1.1679f, -4.1426f, -1.1386f)
                close()
                moveToRelative(18.8574f, 0f)
                curveToRelative(-0.9528f, 0.0168f, -1.9351f, 0.2075f, -2.834f, 0.5898f)
                curveToRelative(-1.7978f, 0.7646f, -3.267f, 2.3f, -3.914f, 3.8613f)
                lineTo(8.1719f, 20.6211f)
                curveToRelative(-0.0507f, 0.1103f, -0.0512f, 0.2522f, -0.002f, 0.3633f)
                curveToRelative(0.0459f, 0.1124f, 0.149f, 0.21f, 0.2637f, 0.25f)
                curveToRelative(1.5734f, 0.617f, 3.6982f, 0.622f, 5.496f, -0.1426f)
                curveToRelative(1.7978f, -0.7646f, 3.269f, -2.3f, 3.9161f, -3.8613f)
                lineToRelative(6.1152f, -13.8516f)
                curveToRelative(0.0508f, -0.1103f, 0.0512f, -0.2523f, 0.002f, -0.3633f)
                curveToRelative(-0.0458f, -0.1124f, -0.147f, -0.21f, -0.2617f, -0.25f)
                curveToRelative(-0.7867f, -0.3085f, -1.7113f, -0.464f, -2.664f, -0.4472f)
                close()
            }
        }.build()
        return _Vectary!!
    }

@Suppress("ObjectPropertyName")
private var _Vectary: ImageVector? = null
