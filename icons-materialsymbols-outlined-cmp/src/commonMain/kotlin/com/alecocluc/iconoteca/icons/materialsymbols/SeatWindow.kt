package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SeatWindow: ImageVector
    get() {
        if (_SeatWindow != null) {
            return _SeatWindow!!
        }
        _SeatWindow = ImageVector.Builder(
            name = "SeatWindow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(583f, 340f)
                quadTo(573f, 340f, 565f, 334f)
                quadTo(557f, 328f, 554f, 318f)
                lineTo(497f, 118f)
                quadTo(493f, 104f, 502f, 92f)
                quadTo(511f, 80f, 526f, 80f)
                lineTo(789f, 80f)
                quadTo(799f, 80f, 807f, 86f)
                quadTo(815f, 92f, 818f, 102f)
                lineTo(875f, 302f)
                quadTo(879f, 316f, 870f, 328f)
                quadTo(861f, 340f, 846f, 340f)
                lineTo(583f, 340f)
                close()
                moveTo(606f, 280f)
                lineTo(806f, 280f)
                lineTo(766f, 140f)
                lineTo(566f, 140f)
                lineTo(606f, 280f)
                close()
                moveTo(265f, 280f)
                quadTo(236f, 280f, 216f, 260f)
                quadTo(196f, 240f, 196f, 211f)
                quadTo(196f, 182f, 216f, 161f)
                quadTo(236f, 140f, 265f, 140f)
                quadTo(294f, 140f, 315f, 161f)
                quadTo(336f, 182f, 336f, 211f)
                quadTo(336f, 240f, 315f, 260f)
                quadTo(294f, 280f, 265f, 280f)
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
                moveTo(762f, 940f)
                lineTo(644f, 735f)
                lineTo(330f, 735f)
                quadTo(304f, 735f, 283.5f, 720f)
                quadTo(263f, 705f, 258f, 680f)
                lineTo(211f, 432f)
                quadTo(202f, 386f, 234f, 350.5f)
                quadTo(266f, 315f, 314f, 315f)
                quadTo(349f, 315f, 374f, 337.5f)
                quadTo(399f, 360f, 406f, 394f)
                lineTo(452f, 634f)
                lineTo(618f, 634f)
                quadTo(638f, 634f, 653f, 646f)
                quadTo(668f, 658f, 678f, 675f)
                lineTo(815f, 910f)
                lineTo(762f, 940f)
                close()
                moveTo(606f, 280f)
                lineTo(566f, 140f)
                lineTo(606f, 280f)
                close()
            }
        }.build()
        return _SeatWindow!!
    }

@Suppress("ObjectPropertyName")
private var _SeatWindow: ImageVector? = null
