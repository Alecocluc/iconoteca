package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Shuffle: ImageVector
    get() {
        if (_Shuffle != null) {
            return _Shuffle!!
        }
        _Shuffle = ImageVector.Builder(
            name = "Shuffle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(606f, 800f)
                quadTo(593f, 800f, 584.5f, 791.5f)
                quadTo(576f, 783f, 576f, 770f)
                quadTo(576f, 757f, 584.5f, 748.5f)
                quadTo(593f, 740f, 606f, 740f)
                lineTo(696f, 740f)
                lineTo(543f, 588f)
                quadTo(534f, 579f, 534f, 567f)
                quadTo(534f, 555f, 543f, 546f)
                quadTo(552f, 537f, 564.5f, 536.5f)
                quadTo(577f, 536f, 586f, 545f)
                lineTo(740f, 698f)
                lineTo(740f, 607f)
                quadTo(740f, 594f, 748.5f, 585.5f)
                quadTo(757f, 577f, 770f, 577f)
                quadTo(783f, 577f, 791.5f, 585.5f)
                quadTo(800f, 594f, 800f, 607f)
                lineTo(800f, 770f)
                quadTo(800f, 783f, 791.5f, 791.5f)
                quadTo(783f, 800f, 770f, 800f)
                lineTo(606f, 800f)
                close()
                moveTo(170f, 790f)
                quadTo(161f, 781f, 161f, 769f)
                quadTo(161f, 757f, 170f, 748f)
                lineTo(698f, 220f)
                lineTo(606f, 220f)
                quadTo(593f, 220f, 584.5f, 211.5f)
                quadTo(576f, 203f, 576f, 190f)
                quadTo(576f, 177f, 584.5f, 168.5f)
                quadTo(593f, 160f, 606f, 160f)
                lineTo(770f, 160f)
                quadTo(783f, 160f, 791.5f, 168.5f)
                quadTo(800f, 177f, 800f, 190f)
                lineTo(800f, 353f)
                quadTo(800f, 366f, 791.5f, 374.5f)
                quadTo(783f, 383f, 770f, 383f)
                quadTo(757f, 383f, 748.5f, 374.5f)
                quadTo(740f, 366f, 740f, 353f)
                lineTo(740f, 263f)
                lineTo(212f, 791f)
                quadTo(203f, 800f, 191f, 799.5f)
                quadTo(179f, 799f, 170f, 790f)
                close()
                moveTo(169f, 211f)
                quadTo(160f, 202f, 160f, 189.5f)
                quadTo(160f, 177f, 169f, 168f)
                quadTo(178f, 159f, 190f, 159f)
                quadTo(202f, 159f, 211f, 168f)
                lineTo(416f, 373f)
                quadTo(425f, 382f, 425.5f, 394f)
                quadTo(426f, 406f, 417f, 415f)
                quadTo(408f, 424f, 395.5f, 424f)
                quadTo(383f, 424f, 374f, 415f)
                lineTo(169f, 211f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null
