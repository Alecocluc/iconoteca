package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Brightness2: ImageVector
    get() {
        if (_Brightness2 != null) {
            return _Brightness2!!
        }
        _Brightness2 = ImageVector.Builder(
            name = "Brightness2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(381f, 880f)
                quadTo(343f, 880f, 305.5f, 872.5f)
                quadTo(268f, 865f, 233f, 851f)
                quadTo(224f, 848f, 218.5f, 840f)
                quadTo(213f, 832f, 213f, 823f)
                quadTo(213f, 817f, 215.5f, 811.5f)
                quadTo(218f, 806f, 223f, 801f)
                quadTo(291f, 738f, 332f, 656f)
                quadTo(373f, 574f, 373f, 481f)
                quadTo(373f, 388f, 331.5f, 306f)
                quadTo(290f, 224f, 222f, 160f)
                quadTo(217f, 155f, 214.5f, 149.5f)
                quadTo(212f, 144f, 212f, 138f)
                quadTo(212f, 129f, 217.5f, 121f)
                quadTo(223f, 113f, 232f, 110f)
                quadTo(268f, 96f, 305.5f, 88f)
                quadTo(343f, 80f, 382f, 80f)
                quadTo(463f, 80f, 534.5f, 111.5f)
                quadTo(606f, 143f, 659f, 197.5f)
                quadTo(712f, 252f, 742.5f, 324.5f)
                quadTo(773f, 397f, 773f, 479f)
                quadTo(773f, 561f, 742.5f, 634f)
                quadTo(712f, 707f, 659f, 762f)
                quadTo(606f, 817f, 534.5f, 848.5f)
                quadTo(463f, 880f, 381f, 880f)
                close()
            }
        }.build()
        return _Brightness2!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness2: ImageVector? = null
