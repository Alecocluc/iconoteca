package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Roofing: ImageVector
    get() {
        if (_Roofing != null) {
            return _Roofing!!
        }
        _Roofing = ImageVector.Builder(
            name = "Roofing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(427f, 800f)
                quadTo(402.25f, 800f, 384.63f, 782.37f)
                quadTo(367f, 764.75f, 367f, 740f)
                lineTo(367f, 634f)
                quadTo(367f, 609.25f, 384.63f, 591.62f)
                quadTo(402.25f, 574f, 427f, 574f)
                lineTo(533f, 574f)
                quadTo(557.75f, 574f, 575.38f, 591.62f)
                quadTo(593f, 609.25f, 593f, 634f)
                lineTo(593f, 740f)
                quadTo(593f, 764.75f, 575.38f, 782.37f)
                quadTo(557.75f, 800f, 533f, 800f)
                lineTo(427f, 800f)
                close()
                moveTo(427f, 740f)
                lineTo(533f, 740f)
                lineTo(533f, 634f)
                lineTo(427f, 634f)
                lineTo(427f, 740f)
                close()
                moveTo(100f, 486f)
                quadTo(89.65f, 494f, 77.83f, 492f)
                quadTo(66f, 490f, 58f, 480f)
                quadTo(50f, 470f, 51.94f, 457.81f)
                quadTo(53.89f, 445.62f, 64f, 438f)
                lineTo(444f, 147f)
                quadTo(451.94f, 141f, 460.97f, 138f)
                quadTo(470f, 135f, 480f, 135f)
                quadTo(490f, 135f, 499.03f, 138f)
                quadTo(508.06f, 141f, 516f, 147f)
                lineTo(658f, 255f)
                lineTo(658f, 210f)
                quadTo(658f, 189.17f, 672.62f, 174.58f)
                quadTo(687.24f, 160f, 708.12f, 160f)
                quadTo(729f, 160f, 743.5f, 174.58f)
                quadTo(758f, 189.17f, 758f, 210f)
                lineTo(758f, 332f)
                lineTo(897f, 438f)
                quadTo(906.94f, 445.62f, 908.47f, 457.81f)
                quadTo(910f, 470f, 902f, 480f)
                quadTo(894f, 490f, 882.17f, 492f)
                quadTo(870.35f, 494f, 860f, 486f)
                lineTo(480f, 195f)
                lineTo(100f, 486f)
                close()
                moveTo(480f, 687f)
                close()
            }
        }.build()
        return _Roofing!!
    }

@Suppress("ObjectPropertyName")
private var _Roofing: ImageVector? = null
