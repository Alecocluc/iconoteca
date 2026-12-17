package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SeatWindow: ImageVector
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
                moveTo(561f, 340f)
                lineTo(486f, 80f)
                lineTo(811f, 80f)
                lineTo(886f, 340f)
                lineTo(561f, 340f)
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
                moveTo(185f, 840f)
                lineTo(80f, 315f)
                lineTo(143f, 315f)
                lineTo(230f, 780f)
                lineTo(522f, 780f)
                lineTo(522f, 840f)
                lineTo(185f, 840f)
                close()
                moveTo(268f, 735f)
                lineTo(211f, 432f)
                quadTo(202f, 386f, 234f, 350.5f)
                quadTo(266f, 315f, 314f, 315f)
                quadTo(349f, 315f, 374f, 337.5f)
                quadTo(399f, 360f, 406f, 394f)
                lineTo(452f, 634f)
                lineTo(654f, 634f)
                lineTo(815f, 910f)
                lineTo(762f, 940f)
                lineTo(644f, 735f)
                lineTo(268f, 735f)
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
