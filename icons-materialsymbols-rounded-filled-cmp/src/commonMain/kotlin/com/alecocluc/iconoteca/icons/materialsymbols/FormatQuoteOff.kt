package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatQuoteOff: ImageVector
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
                moveTo(835f, 880f)
                quadTo(826f, 889f, 813.5f, 889f)
                quadTo(801f, 889f, 792f, 880f)
                lineTo(434f, 523f)
                lineTo(329f, 705f)
                quadTo(325f, 713f, 317.5f, 716.5f)
                quadTo(310f, 720f, 302f, 720f)
                quadTo(284f, 720f, 275f, 704.5f)
                quadTo(266f, 689f, 275f, 673f)
                lineTo(342f, 558f)
                quadTo(337f, 559f, 331f, 559.5f)
                quadTo(325f, 560f, 320f, 560f)
                quadTo(254f, 560f, 207f, 513f)
                quadTo(160f, 466f, 160f, 400f)
                quadTo(160f, 368f, 171.5f, 341f)
                quadTo(183f, 314f, 203f, 292f)
                lineTo(89f, 178f)
                quadTo(80f, 169f, 80f, 156.5f)
                quadTo(80f, 144f, 89f, 135f)
                quadTo(98f, 126f, 110.5f, 126f)
                quadTo(123f, 126f, 132f, 135f)
                lineTo(835f, 838f)
                quadTo(844f, 847f, 844f, 859f)
                quadTo(844f, 871f, 835f, 880f)
                close()
                moveTo(697f, 615f)
                lineTo(538f, 456f)
                quadTo(526f, 444f, 520.5f, 429.5f)
                quadTo(515f, 415f, 515f, 398f)
                quadTo(515f, 372f, 526.5f, 346f)
                quadTo(538f, 320f, 557f, 297f)
                quadTo(579f, 271f, 610.5f, 255.5f)
                quadTo(642f, 240f, 680f, 240f)
                quadTo(746f, 240f, 793f, 287f)
                quadTo(840f, 334f, 840f, 400f)
                quadTo(840f, 421f, 834.5f, 441.5f)
                quadTo(829f, 462f, 818f, 480f)
                lineTo(744f, 609f)
                quadTo(736f, 622f, 722f, 624f)
                quadTo(708f, 626f, 697f, 615f)
                close()
            }
        }.build()
        return _FormatQuoteOff!!
    }

@Suppress("ObjectPropertyName")
private var _FormatQuoteOff: ImageVector? = null
