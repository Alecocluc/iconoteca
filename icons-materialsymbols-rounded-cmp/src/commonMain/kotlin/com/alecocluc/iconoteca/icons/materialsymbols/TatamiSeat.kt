package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TatamiSeat: ImageVector
    get() {
        if (_TatamiSeat != null) {
            return _TatamiSeat!!
        }
        _TatamiSeat = ImageVector.Builder(
            name = "TatamiSeat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 840f)
                quadTo(238f, 840f, 206f, 824f)
                quadTo(174f, 808f, 152f, 779f)
                quadTo(129f, 750f, 122.5f, 714f)
                quadTo(116f, 678f, 126f, 643f)
                lineTo(151f, 556f)
                lineTo(123f, 155f)
                quadTo(122f, 142f, 130f, 133f)
                quadTo(138f, 124f, 151f, 123f)
                lineTo(192f, 120f)
                quadTo(255f, 115f, 303f, 157f)
                quadTo(351f, 199f, 356f, 263f)
                lineTo(365f, 386f)
                quadTo(370f, 449f, 328.5f, 497.5f)
                quadTo(287f, 546f, 223f, 551f)
                lineTo(184f, 660f)
                quadTo(178f, 681f, 182f, 703f)
                quadTo(186f, 725f, 200f, 743f)
                quadTo(206f, 751f, 215f, 758.5f)
                quadTo(224f, 766f, 244f, 777f)
                quadTo(249f, 708f, 293.5f, 661.5f)
                quadTo(338f, 615f, 398f, 615f)
                lineTo(687f, 615f)
                quadTo(751f, 615f, 796f, 660f)
                quadTo(841f, 705f, 841f, 769f)
                lineTo(841f, 810f)
                quadTo(841f, 823f, 832.5f, 831.5f)
                quadTo(824f, 840f, 811f, 840f)
                lineTo(274f, 840f)
                close()
                moveTo(304f, 780f)
                lineTo(781f, 769f)
                quadTo(781f, 730f, 753.5f, 702.5f)
                quadTo(726f, 675f, 687f, 675f)
                lineTo(398f, 675f)
                quadTo(359f, 675f, 331.5f, 705.5f)
                quadTo(304f, 736f, 304f, 780f)
                close()
                moveTo(207f, 492f)
                quadTo(251f, 489f, 279.5f, 459.5f)
                quadTo(308f, 430f, 305f, 391f)
                lineTo(296f, 268f)
                quadTo(294f, 229f, 261.5f, 203.5f)
                quadTo(229f, 178f, 185f, 181f)
                lineTo(207f, 492f)
                close()
                moveTo(543f, 780f)
                close()
                moveTo(196f, 334f)
                close()
            }
        }.build()
        return _TatamiSeat!!
    }

@Suppress("ObjectPropertyName")
private var _TatamiSeat: ImageVector? = null
