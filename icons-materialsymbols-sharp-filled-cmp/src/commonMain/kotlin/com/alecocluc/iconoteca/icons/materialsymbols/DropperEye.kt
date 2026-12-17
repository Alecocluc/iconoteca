package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DropperEye: ImageVector
    get() {
        if (_DropperEye != null) {
            return _DropperEye!!
        }
        _DropperEye = ImageVector.Builder(
            name = "DropperEye",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 672f)
                lineTo(497f, 295f)
                lineTo(425f, 223f)
                lineTo(466f, 182f)
                lineTo(558f, 274f)
                lineTo(724f, 108f)
                lineTo(852f, 236f)
                lineTo(686f, 402f)
                lineTo(758f, 474f)
                lineTo(717f, 515f)
                lineTo(535f, 338f)
                lineTo(180f, 693f)
                lineTo(180f, 780f)
                lineTo(291f, 780f)
                quadTo(299f, 797f, 308f, 811.5f)
                quadTo(317f, 826f, 328f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(611f, 920f)
                quadTo(523f, 920f, 450f, 875f)
                quadTo(377f, 830f, 342f, 750f)
                quadTo(377f, 670f, 450f, 625f)
                quadTo(523f, 580f, 611f, 580f)
                quadTo(699f, 580f, 772f, 625f)
                quadTo(845f, 670f, 880f, 750f)
                quadTo(847f, 831f, 773f, 875.5f)
                quadTo(699f, 920f, 611f, 920f)
                close()
                moveTo(675f, 814f)
                quadTo(701f, 788f, 701f, 750f)
                quadTo(701f, 712f, 675f, 686f)
                quadTo(649f, 660f, 611f, 660f)
                quadTo(573f, 660f, 547f, 686f)
                quadTo(521f, 712f, 521f, 750f)
                quadTo(521f, 788f, 547f, 814f)
                quadTo(573f, 840f, 611f, 840f)
                quadTo(649f, 840f, 675f, 814f)
                close()
                moveTo(575.5f, 785.5f)
                quadTo(561f, 771f, 561f, 750f)
                quadTo(561f, 729f, 575.5f, 714.5f)
                quadTo(590f, 700f, 611f, 700f)
                quadTo(632f, 700f, 646.5f, 714.5f)
                quadTo(661f, 729f, 661f, 750f)
                quadTo(661f, 771f, 646.5f, 785.5f)
                quadTo(632f, 800f, 611f, 800f)
                quadTo(590f, 800f, 575.5f, 785.5f)
                close()
            }
        }.build()
        return _DropperEye!!
    }

@Suppress("ObjectPropertyName")
private var _DropperEye: ImageVector? = null
