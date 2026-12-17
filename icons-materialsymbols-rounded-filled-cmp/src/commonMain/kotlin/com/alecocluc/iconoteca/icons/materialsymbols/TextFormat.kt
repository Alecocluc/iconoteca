package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextFormat: ImageVector
    get() {
        if (_TextFormat != null) {
            return _TextFormat!!
        }
        _TextFormat = ImageVector.Builder(
            name = "TextFormat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 760f)
                quadTo(217f, 760f, 208.5f, 751.5f)
                quadTo(200f, 743f, 200f, 730f)
                quadTo(200f, 717f, 208.5f, 708.5f)
                quadTo(217f, 700f, 230f, 700f)
                lineTo(730f, 700f)
                quadTo(743f, 700f, 751.5f, 708.5f)
                quadTo(760f, 717f, 760f, 730f)
                quadTo(760f, 743f, 751.5f, 751.5f)
                quadTo(743f, 760f, 730f, 760f)
                lineTo(230f, 760f)
                close()
                moveTo(290f, 565f)
                lineTo(444f, 177f)
                quadTo(447f, 169f, 454f, 164.5f)
                quadTo(461f, 160f, 469f, 160f)
                lineTo(491f, 160f)
                quadTo(499f, 160f, 506f, 164.5f)
                quadTo(513f, 169f, 516f, 177f)
                lineTo(670f, 566f)
                quadTo(675f, 579f, 668f, 589.5f)
                quadTo(661f, 600f, 647f, 600f)
                quadTo(639f, 600f, 632.5f, 595.5f)
                quadTo(626f, 591f, 623f, 583f)
                lineTo(584f, 481f)
                lineTo(376f, 481f)
                lineTo(337f, 584f)
                quadTo(334f, 592f, 328f, 596f)
                quadTo(322f, 600f, 314f, 600f)
                quadTo(300f, 600f, 292.5f, 589f)
                quadTo(285f, 578f, 290f, 565f)
                close()
                moveTo(393f, 436f)
                lineTo(567f, 436f)
                lineTo(482f, 214f)
                lineTo(478f, 214f)
                lineTo(393f, 436f)
                close()
            }
        }.build()
        return _TextFormat!!
    }

@Suppress("ObjectPropertyName")
private var _TextFormat: ImageVector? = null
