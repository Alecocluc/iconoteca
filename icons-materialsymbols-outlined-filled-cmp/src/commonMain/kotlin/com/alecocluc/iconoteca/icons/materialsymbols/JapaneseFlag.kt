package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.JapaneseFlag: ImageVector
    get() {
        if (_JapaneseFlag != null) {
            return _JapaneseFlag!!
        }
        _JapaneseFlag = ImageVector.Builder(
            name = "JapaneseFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(561.5f, 499.5f)
                quadTo(595f, 466f, 595f, 418f)
                quadTo(595f, 370f, 561.5f, 336.5f)
                quadTo(528f, 303f, 480f, 303f)
                quadTo(432f, 303f, 398.5f, 336.5f)
                quadTo(365f, 370f, 365f, 418f)
                quadTo(365f, 466f, 398.5f, 499.5f)
                quadTo(432f, 533f, 480f, 533f)
                quadTo(528f, 533f, 561.5f, 499.5f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 140f)
                quadTo(208f, 129f, 236.5f, 124.5f)
                quadTo(265f, 120f, 291f, 120f)
                quadTo(343f, 120f, 393.5f, 134.5f)
                quadTo(444f, 149f, 489f, 176f)
                quadTo(536f, 204f, 589f, 218.5f)
                quadTo(642f, 233f, 696f, 233f)
                quadTo(723f, 233f, 748.5f, 230.5f)
                quadTo(774f, 228f, 800f, 226f)
                lineTo(800f, 708f)
                quadTo(774f, 710f, 748.5f, 713f)
                quadTo(723f, 716f, 697f, 716f)
                quadTo(645f, 716f, 594.5f, 702f)
                quadTo(544f, 688f, 498f, 660f)
                quadTo(450f, 631f, 398f, 616.5f)
                quadTo(346f, 602f, 292f, 602f)
                quadTo(275f, 602f, 258f, 603.5f)
                quadTo(241f, 605f, 220f, 609f)
                lineTo(220f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _JapaneseFlag!!
    }

@Suppress("ObjectPropertyName")
private var _JapaneseFlag: ImageVector? = null
