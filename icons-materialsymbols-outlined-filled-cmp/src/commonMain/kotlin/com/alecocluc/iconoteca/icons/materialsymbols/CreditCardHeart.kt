package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CreditCardHeart: ImageVector
    get() {
        if (_CreditCardHeart != null) {
            return _CreditCardHeart!!
        }
        _CreditCardHeart = ImageVector.Builder(
            name = "CreditCardHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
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
                lineTo(140f, 800f)
                close()
                moveTo(716f, 840f)
                lineTo(576f, 700f)
                quadTo(563f, 687f, 557.5f, 672f)
                quadTo(552f, 657f, 552f, 642f)
                quadTo(552f, 610f, 575f, 585f)
                quadTo(598f, 560f, 634f, 560f)
                quadTo(662f, 560f, 678f, 573f)
                quadTo(694f, 586f, 716f, 608f)
                quadTo(736f, 588f, 752.5f, 574f)
                quadTo(769f, 560f, 798f, 560f)
                quadTo(835f, 560f, 857.5f, 585.5f)
                quadTo(880f, 611f, 880f, 643f)
                quadTo(880f, 658f, 874f, 673f)
                quadTo(868f, 688f, 856f, 700f)
                lineTo(716f, 840f)
                close()
            }
        }.build()
        return _CreditCardHeart!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardHeart: ImageVector? = null
