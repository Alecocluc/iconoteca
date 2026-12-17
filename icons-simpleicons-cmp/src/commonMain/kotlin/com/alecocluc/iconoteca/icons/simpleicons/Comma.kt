package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Comma: ImageVector
    get() {
        if (_Comma != null) {
            return _Comma!!
        }
        _Comma = ImageVector.Builder(
            name = "Comma",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.72682f, 24f)
                curveToRelative(0f, -0.55531f, -0.0434f, -1.02051f, 0.02045f, -1.46891f)
                curveToRelative(0.0272f, -0.1912f, 0.25037f, -0.39595f, 0.43237f, -0.51143f)
                curveToRelative(0.88731f, -0.56315f, 1.85122f, -1.01275f, 2.67734f, -1.65857f)
                curveToRelative(2.67584f, -2.09206f, 4.26201f, -4.84612f, 4.3487f, -8.42366f)
                curveToRelative(0.02452f, -1.01583f, -0.34891f, -1.2696f, -1.20211f, -0.87389f)
                curveToRelative(-2.4628f, 1.1424f, -5.11119f, 0.47263f, -6.5246f, -1.65034f)
                curveToRelative(-1.54137f, -2.3155f, -1.32431f, -5.3984f, 0.52253f, -7.4211f)
                curveToRelative(2.359f, -2.58344f, 6.24053f, -2.66074f, 8.91722f, -0.19346f)
                curveToRelative(1.60337f, 1.47794f, 2.3652f, 3.38627f, 2.5552f, 5.5569f)
                curveToRelative(0.63691f, 7.27188f, -3.01046f, 13.2657f, -9.64881f, 15.89874f)
                curveToRelative(-0.657f, 0.26045f, -1.3307f, 0.4744f, -2.09828f, 0.74571f)
            }
        }.build()
        return _Comma!!
    }

@Suppress("ObjectPropertyName")
private var _Comma: ImageVector? = null
