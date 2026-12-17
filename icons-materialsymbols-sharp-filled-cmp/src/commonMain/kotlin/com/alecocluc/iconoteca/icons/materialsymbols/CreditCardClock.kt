package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CreditCardClock: ImageVector
    get() {
        if (_CreditCardClock != null) {
            return _CreditCardClock!!
        }
        _CreditCardClock = ImageVector.Builder(
            name = "CreditCardClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(798f, 823f)
                lineTo(826f, 795f)
                lineTo(731f, 700f)
                lineTo(731f, 568f)
                lineTo(692f, 568f)
                lineTo(692f, 714f)
                lineTo(798f, 823f)
                close()
                moveTo(720.36f, 925f)
                quadTo(626.6f, 925f, 561.3f, 860f)
                quadTo(496f, 795f, 496f, 702f)
                quadTo(496f, 609f, 561.3f, 543.5f)
                quadTo(626.6f, 478f, 720.36f, 478f)
                quadTo(813f, 478f, 878f, 543.53f)
                quadTo(943f, 609.06f, 943f, 702.03f)
                quadTo(943f, 795f, 878f, 860f)
                quadTo(813f, 925f, 720.36f, 925f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 473f)
                quadTo(866.34f, 462.76f, 851.17f, 454.88f)
                quadTo(836f, 447f, 820f, 440f)
                lineTo(820f, 329f)
                lineTo(140f, 329f)
                lineTo(140f, 458f)
                lineTo(575f, 458f)
                quadTo(512f, 495f, 474f, 558.5f)
                quadTo(436f, 622f, 436f, 700f)
                quadTo(436f, 726.49f, 440.5f, 751.75f)
                quadTo(445f, 777f, 454f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _CreditCardClock!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardClock: ImageVector? = null
