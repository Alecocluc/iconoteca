package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SeatRead: ImageVector
    get() {
        if (_SeatRead != null) {
            return _SeatRead!!
        }
        _SeatRead = ImageVector.Builder(
            name = "SeatRead",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275f, 280f)
                quadTo(243f, 280f, 219.5f, 256.5f)
                quadTo(196f, 233f, 196f, 201f)
                quadTo(196f, 168f, 219.5f, 144f)
                quadTo(243f, 120f, 275f, 120f)
                quadTo(308f, 120f, 332f, 144f)
                quadTo(356f, 168f, 356f, 201f)
                quadTo(356f, 233f, 332f, 256.5f)
                quadTo(308f, 280f, 275f, 280f)
                close()
                moveTo(762f, 940f)
                lineTo(644f, 735f)
                lineTo(330f, 735f)
                quadTo(304f, 735f, 283.5f, 720f)
                quadTo(263f, 705f, 258f, 680f)
                lineTo(210f, 430f)
                quadTo(201f, 384f, 232.5f, 349.5f)
                quadTo(264f, 315f, 312f, 315f)
                quadTo(334f, 315f, 353.5f, 324f)
                quadTo(373f, 333f, 386f, 350f)
                lineTo(488f, 484f)
                lineTo(596f, 406f)
                lineTo(563f, 390f)
                quadTo(558f, 387f, 556f, 381f)
                quadTo(554f, 375f, 556f, 370f)
                lineTo(603f, 271f)
                quadTo(606f, 265f, 611.5f, 263f)
                quadTo(617f, 261f, 623f, 264f)
                lineTo(676f, 290f)
                quadTo(681f, 293f, 683f, 299f)
                quadTo(685f, 305f, 683f, 310f)
                lineTo(642f, 399f)
                lineTo(663f, 431f)
                lineTo(476f, 570f)
                lineTo(434f, 538f)
                lineTo(453f, 634f)
                lineTo(618f, 634f)
                quadTo(638f, 634f, 653f, 646f)
                quadTo(668f, 658f, 678f, 675f)
                lineTo(815f, 910f)
                lineTo(762f, 940f)
                close()
                moveTo(522f, 840f)
                lineTo(241f, 840f)
                quadTo(215f, 840f, 196.5f, 823f)
                quadTo(178f, 806f, 173f, 780f)
                lineTo(80f, 315f)
                lineTo(143f, 315f)
                lineTo(230f, 780f)
                lineTo(522f, 780f)
                lineTo(522f, 840f)
                close()
            }
        }.build()
        return _SeatRead!!
    }

@Suppress("ObjectPropertyName")
private var _SeatRead: ImageVector? = null
