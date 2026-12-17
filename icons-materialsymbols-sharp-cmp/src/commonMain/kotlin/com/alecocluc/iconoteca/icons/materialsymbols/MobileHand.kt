package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileHand: ImageVector
    get() {
        if (_MobileHand != null) {
            return _MobileHand!!
        }
        _MobileHand = ImageVector.Builder(
            name = "MobileHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(647f, 920f)
                quadTo(624f, 920f, 602.5f, 911f)
                quadTo(581f, 902f, 566f, 884f)
                lineTo(369f, 649f)
                lineTo(431f, 585f)
                lineTo(618f, 661f)
                lineTo(618f, 290f)
                lineTo(678f, 290f)
                lineTo(840f, 452f)
                lineTo(840f, 770f)
                quadTo(840f, 833f, 796.5f, 876.5f)
                quadTo(753f, 920f, 690f, 920f)
                lineTo(647f, 920f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(678f, 80f)
                lineTo(678f, 290f)
                lineTo(618f, 290f)
                lineTo(618f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(512f, 820f)
                lineTo(563f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(440.5f, 271.5f)
                quadTo(449f, 263f, 449f, 250f)
                quadTo(449f, 237f, 440.5f, 228.5f)
                quadTo(432f, 220f, 419f, 220f)
                quadTo(406f, 220f, 397.5f, 228.5f)
                quadTo(389f, 237f, 389f, 250f)
                quadTo(389f, 263f, 397.5f, 271.5f)
                quadTo(406f, 280f, 419f, 280f)
                quadTo(432f, 280f, 440.5f, 271.5f)
                close()
                moveTo(648f, 860f)
                lineTo(690f, 860f)
                quadTo(728f, 860f, 754f, 833.5f)
                quadTo(780f, 807f, 780f, 770f)
                lineTo(780f, 478f)
                lineTo(678f, 376f)
                lineTo(678f, 759f)
                lineTo(457f, 659f)
                lineTo(609f, 842f)
                quadTo(616f, 851f, 626.5f, 855.5f)
                quadTo(637f, 860f, 648f, 860f)
                close()
            }
        }.build()
        return _MobileHand!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHand: ImageVector? = null
