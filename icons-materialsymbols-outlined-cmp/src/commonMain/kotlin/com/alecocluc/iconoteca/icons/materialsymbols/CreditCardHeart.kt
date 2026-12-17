package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CreditCardHeart: ImageVector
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
                moveTo(140f, 740f)
                lineTo(140f, 420f)
                lineTo(140f, 440f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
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
                moveTo(140f, 329f)
                lineTo(820f, 329f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 329f)
                close()
                moveTo(454f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 473f)
                quadTo(845f, 448f, 803.5f, 434f)
                quadTo(762f, 420f, 716f, 420f)
                quadTo(678f, 420f, 642f, 430f)
                quadTo(606f, 440f, 575f, 458f)
                lineTo(140f, 458f)
                lineTo(140f, 740f)
                lineTo(439f, 740f)
                quadTo(441f, 755.84f, 445f, 770.92f)
                quadTo(449f, 786f, 454f, 800f)
                close()
            }
        }.build()
        return _CreditCardHeart!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardHeart: ImageVector? = null
