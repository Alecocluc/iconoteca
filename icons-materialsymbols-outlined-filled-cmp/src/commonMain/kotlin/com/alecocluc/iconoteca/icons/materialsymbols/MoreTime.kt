package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoreTime: ImageVector
    get() {
        if (_MoreTime != null) {
            return _MoreTime!!
        }
        _MoreTime = ImageVector.Builder(
            name = "MoreTime",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(299.5f, 811.5f)
                quadTo(234f, 783f, 185.5f, 734.5f)
                quadTo(137f, 686f, 108.5f, 620.5f)
                quadTo(80f, 555f, 80f, 480f)
                quadTo(80f, 405f, 108.5f, 339.5f)
                quadTo(137f, 274f, 186f, 225.5f)
                quadTo(235f, 177f, 300.5f, 148.5f)
                quadTo(366f, 120f, 441f, 120f)
                quadTo(467f, 120f, 493.5f, 124f)
                quadTo(520f, 128f, 548f, 136f)
                lineTo(548f, 200f)
                quadTo(522f, 190f, 495f, 185f)
                quadTo(468f, 180f, 441f, 180f)
                quadTo(316f, 180f, 228f, 267.5f)
                quadTo(140f, 355f, 140f, 480f)
                quadTo(140f, 605f, 227.5f, 692.5f)
                quadTo(315f, 780f, 440f, 780f)
                quadTo(565f, 780f, 652.5f, 692.5f)
                quadTo(740f, 605f, 740f, 480f)
                quadTo(740f, 465f, 738.5f, 448.5f)
                quadTo(737f, 432f, 733f, 411f)
                lineTo(794f, 411f)
                quadTo(797f, 428f, 798.5f, 445.5f)
                quadTo(800f, 463f, 800f, 480f)
                quadTo(800f, 555f, 771.5f, 620.5f)
                quadTo(743f, 686f, 694.5f, 734.5f)
                quadTo(646f, 783f, 580.5f, 811.5f)
                quadTo(515f, 840f, 440f, 840f)
                quadTo(365f, 840f, 299.5f, 811.5f)
                close()
                moveTo(556f, 647f)
                lineTo(404f, 495f)
                lineTo(404f, 280f)
                lineTo(464f, 280f)
                lineTo(464f, 471f)
                lineTo(598f, 605f)
                lineTo(556f, 647f)
                close()
                moveTo(734f, 351f)
                lineTo(734f, 226f)
                lineTo(608f, 226f)
                lineTo(608f, 166f)
                lineTo(734f, 166f)
                lineTo(734f, 40f)
                lineTo(794f, 40f)
                lineTo(794f, 166f)
                lineTo(920f, 166f)
                lineTo(920f, 226f)
                lineTo(794f, 226f)
                lineTo(794f, 351f)
                lineTo(734f, 351f)
                close()
            }
        }.build()
        return _MoreTime!!
    }

@Suppress("ObjectPropertyName")
private var _MoreTime: ImageVector? = null
