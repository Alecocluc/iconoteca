package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatQuoteOff: ImageVector
    get() {
        if (_FormatQuoteOff != null) {
            return _FormatQuoteOff!!
        }
        _FormatQuoteOff = ImageVector.Builder(
            name = "FormatQuoteOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 902f)
                lineTo(434f, 523f)
                lineTo(320f, 720f)
                lineTo(248f, 720f)
                lineTo(342f, 558f)
                quadTo(337f, 559f, 331f, 559.5f)
                quadTo(325f, 560f, 320f, 560f)
                quadTo(254f, 560f, 207f, 513f)
                quadTo(160f, 466f, 160f, 400f)
                quadTo(160f, 368f, 171.5f, 341f)
                quadTo(183f, 314f, 203f, 292f)
                lineTo(68f, 157f)
                lineTo(111f, 114f)
                lineTo(856f, 859f)
                lineTo(813f, 902f)
                close()
                moveTo(725f, 643f)
                lineTo(526f, 444f)
                quadTo(523f, 433f, 521.5f, 422f)
                quadTo(520f, 411f, 520f, 400f)
                quadTo(520f, 334f, 567f, 287f)
                quadTo(614f, 240f, 680f, 240f)
                quadTo(746f, 240f, 793f, 287f)
                quadTo(840f, 334f, 840f, 400f)
                quadTo(840f, 421f, 834.5f, 441f)
                quadTo(829f, 461f, 818f, 480f)
                lineTo(725f, 643f)
                close()
            }
        }.build()
        return _FormatQuoteOff!!
    }

@Suppress("ObjectPropertyName")
private var _FormatQuoteOff: ImageVector? = null
