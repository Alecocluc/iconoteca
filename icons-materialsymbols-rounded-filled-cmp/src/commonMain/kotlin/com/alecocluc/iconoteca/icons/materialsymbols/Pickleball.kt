package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Pickleball: ImageVector
    get() {
        if (_Pickleball != null) {
            return _Pickleball!!
        }
        _Pickleball = ImageVector.Builder(
            name = "Pickleball",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 694f)
                quadTo(332f, 694f, 294.5f, 679f)
                quadTo(257f, 664f, 228f, 635f)
                lineTo(72f, 478f)
                quadTo(56f, 461f, 48f, 440.5f)
                quadTo(40f, 420f, 40f, 398f)
                quadTo(40f, 376f, 48f, 355.5f)
                quadTo(56f, 335f, 72f, 318f)
                lineTo(235f, 154f)
                quadTo(252f, 137f, 272.5f, 129f)
                quadTo(293f, 121f, 315f, 121f)
                quadTo(337f, 121f, 357f, 129f)
                quadTo(377f, 137f, 394f, 154f)
                lineTo(549f, 311f)
                quadTo(578f, 341f, 593f, 378.5f)
                quadTo(608f, 416f, 608f, 455f)
                quadTo(608f, 493f, 594f, 529f)
                quadTo(580f, 565f, 551f, 594f)
                lineTo(771f, 816f)
                quadTo(780f, 825f, 780f, 837f)
                quadTo(780f, 849f, 771f, 858f)
                quadTo(762f, 867f, 749.5f, 867f)
                quadTo(737f, 867f, 728f, 858f)
                lineTo(508f, 637f)
                quadTo(479f, 666f, 443.5f, 680f)
                quadTo(408f, 694f, 370f, 694f)
                close()
                moveTo(787f, 347f)
                quadTo(732f, 347f, 693.5f, 308f)
                quadTo(655f, 269f, 655f, 213f)
                quadTo(655f, 158f, 693.5f, 119f)
                quadTo(732f, 80f, 787f, 80f)
                quadTo(843f, 80f, 881.5f, 119f)
                quadTo(920f, 158f, 920f, 213f)
                quadTo(920f, 269f, 881.5f, 308f)
                quadTo(843f, 347f, 787f, 347f)
                close()
            }
        }.build()
        return _Pickleball!!
    }

@Suppress("ObjectPropertyName")
private var _Pickleball: ImageVector? = null
