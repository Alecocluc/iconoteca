package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShuffleOn: ImageVector
    get() {
        if (_ShuffleOn != null) {
            return _ShuffleOn!!
        }
        _ShuffleOn = ImageVector.Builder(
            name = "ShuffleOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 920f)
                quadTo(76f, 920f, 58f, 902f)
                quadTo(40f, 884f, 40f, 860f)
                lineTo(40f, 99f)
                quadTo(40f, 76f, 58f, 57.5f)
                quadTo(76f, 39f, 100f, 39f)
                lineTo(861f, 39f)
                quadTo(884f, 39f, 902.5f, 57.5f)
                quadTo(921f, 76f, 921f, 99f)
                lineTo(921f, 860f)
                quadTo(921f, 884f, 902.5f, 902f)
                quadTo(884f, 920f, 861f, 920f)
                lineTo(100f, 920f)
                close()
                moveTo(606f, 800f)
                lineTo(770f, 800f)
                quadTo(783f, 800f, 791.5f, 791.5f)
                quadTo(800f, 783f, 800f, 770f)
                lineTo(800f, 607f)
                quadTo(800f, 594f, 791.5f, 585.5f)
                quadTo(783f, 577f, 770f, 577f)
                quadTo(757f, 577f, 748.5f, 585.5f)
                quadTo(740f, 594f, 740f, 607f)
                lineTo(740f, 698f)
                lineTo(586f, 545f)
                quadTo(577f, 536f, 564.5f, 536.5f)
                quadTo(552f, 537f, 543f, 546f)
                quadTo(534f, 555f, 534f, 567f)
                quadTo(534f, 579f, 543f, 588f)
                lineTo(696f, 740f)
                lineTo(606f, 740f)
                quadTo(593f, 740f, 584.5f, 748.5f)
                quadTo(576f, 757f, 576f, 770f)
                quadTo(576f, 783f, 584.5f, 791.5f)
                quadTo(593f, 800f, 606f, 800f)
                close()
                moveTo(170f, 790f)
                quadTo(179f, 799f, 191f, 799.5f)
                quadTo(203f, 800f, 212f, 791f)
                lineTo(740f, 263f)
                lineTo(740f, 353f)
                quadTo(740f, 366f, 748.5f, 374.5f)
                quadTo(757f, 383f, 770f, 383f)
                quadTo(783f, 383f, 791.5f, 374.5f)
                quadTo(800f, 366f, 800f, 353f)
                lineTo(800f, 190f)
                quadTo(800f, 177f, 791.5f, 168.5f)
                quadTo(783f, 160f, 770f, 160f)
                lineTo(606f, 160f)
                quadTo(593f, 160f, 584.5f, 168.5f)
                quadTo(576f, 177f, 576f, 190f)
                quadTo(576f, 203f, 584.5f, 211.5f)
                quadTo(593f, 220f, 606f, 220f)
                lineTo(698f, 220f)
                lineTo(170f, 748f)
                quadTo(161f, 757f, 161f, 769f)
                quadTo(161f, 781f, 170f, 790f)
                close()
                moveTo(169f, 211f)
                lineTo(373f, 416f)
                quadTo(382f, 425f, 394.5f, 425f)
                quadTo(407f, 425f, 416f, 416f)
                quadTo(425f, 407f, 425f, 394.5f)
                quadTo(425f, 382f, 416f, 373f)
                lineTo(211f, 168f)
                quadTo(202f, 159f, 190f, 159f)
                quadTo(178f, 159f, 169f, 168f)
                quadTo(160f, 177f, 160f, 189.5f)
                quadTo(160f, 202f, 169f, 211f)
                close()
            }
        }.build()
        return _ShuffleOn!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleOn: ImageVector? = null
