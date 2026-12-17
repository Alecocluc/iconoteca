package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SearchHandsFree: ImageVector
    get() {
        if (_SearchHandsFree != null) {
            return _SearchHandsFree!!
        }
        _SearchHandsFree = ImageVector.Builder(
            name = "SearchHandsFree",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 479.5f)
                quadTo(80f, 397f, 111.5f, 324.5f)
                quadTo(143f, 252f, 197.5f, 197.5f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480.5f, 80f)
                quadTo(563f, 80f, 635.5f, 111.5f)
                quadTo(708f, 143f, 762.5f, 197.5f)
                quadTo(817f, 252f, 848.5f, 324.5f)
                quadTo(880f, 397f, 880f, 479.5f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 762.5f, 762.5f)
                quadTo(708f, 817f, 635.5f, 848.5f)
                quadTo(563f, 880f, 480.5f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                close()
                moveTo(450f, 818f)
                lineTo(450f, 664f)
                quadTo(392f, 654f, 350.5f, 611f)
                quadTo(309f, 568f, 296f, 510f)
                lineTo(142f, 510f)
                quadTo(152f, 634f, 239f, 720.5f)
                quadTo(326f, 807f, 450f, 818f)
                close()
                moveTo(510f, 818f)
                quadTo(635f, 808f, 721.5f, 721f)
                quadTo(808f, 634f, 818f, 510f)
                lineTo(664f, 510f)
                quadTo(650f, 568f, 609.5f, 611f)
                quadTo(569f, 654f, 510f, 664f)
                lineTo(510f, 818f)
                close()
                moveTo(142f, 450f)
                lineTo(294f, 450f)
                lineTo(388f, 351f)
                quadTo(396f, 342f, 408f, 337f)
                quadTo(420f, 332f, 432f, 332f)
                lineTo(528f, 332f)
                quadTo(540f, 332f, 552f, 337f)
                quadTo(564f, 342f, 572f, 351f)
                lineTo(666f, 450f)
                lineTo(818f, 450f)
                quadTo(807f, 318f, 709.5f, 229f)
                quadTo(612f, 140f, 480f, 140f)
                quadTo(348f, 140f, 250.5f, 229f)
                quadTo(153f, 318f, 142f, 450f)
                close()
            }
        }.build()
        return _SearchHandsFree!!
    }

@Suppress("ObjectPropertyName")
private var _SearchHandsFree: ImageVector? = null
