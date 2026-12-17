package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Prdotco: ImageVector
    get() {
        if (_Prdotco != null) {
            return _Prdotco!!
        }
        _Prdotco = ImageVector.Builder(
            name = "Prdotco",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9998f, 4.67f)
                curveToRelative(1.876f, -0.0025f, 3.7518f, 0.7157f, 5.1832f, 2.1468f)
                curveToRelative(1.026f, 1.0238f, 1.6037f, 2.1895f, 1.898f, 3.2853f)
                lineToRelative(1.7906f, -1.7905f)
                curveToRelative(0.7157f, -0.7157f, 1.8761f, -0.7157f, 2.5916f, 0f)
                curveToRelative(0.7157f, 0.7155f, 0.7157f, 1.8758f, 0f, 2.5913f)
                lineToRelative(-6.2802f, 6.2803f)
                curveToRelative(-1.4314f, 1.4314f, -3.3073f, 2.1469f, -5.1832f, 2.1469f)
                curveToRelative(-1.8758f, 0f, -3.7517f, -0.7155f, -5.1831f, -2.147f)
                curveToRelative(-0.9442f, -0.944f, -1.5768f, -2.0815f, -1.898f, -3.2848f)
                lineTo(3.128f, 15.6886f)
                curveToRelative(-0.7154f, 0.716f, -1.8758f, 0.716f, -2.5915f, 0f)
                curveToRelative(-0.7153f, -0.7154f, -0.7153f, -1.8758f, 0f, -2.5915f)
                curveToRelative(2.092f, -2.0933f, 4.1908f, -4.1889f, 5.9512f, -5.9502f)
                curveToRelative(1.6938f, -1.8595f, 3.7695f, -2.4746f, 5.5121f, -2.477f)
                close()
                moveToRelative(2.5918f, 4.7384f)
                curveToRelative(-1.4314f, -1.4312f, -3.7521f, -1.4312f, -5.1834f, 0f)
                curveToRelative(-1.4313f, 1.4312f, -1.4313f, 3.7522f, 0f, 5.1834f)
                curveToRelative(1.4313f, 1.4312f, 3.7518f, 1.431f, 5.1831f, -0.0002f)
                curveToRelative(1.4313f, -1.4312f, 1.4313f, -3.752f, 0.0003f, -5.1832f)
                close()
            }
        }.build()
        return _Prdotco!!
    }

@Suppress("ObjectPropertyName")
private var _Prdotco: ImageVector? = null
