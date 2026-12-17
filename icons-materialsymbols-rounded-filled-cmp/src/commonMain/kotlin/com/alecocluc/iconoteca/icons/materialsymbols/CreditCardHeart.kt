package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CreditCardHeart: ImageVector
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
                moveTo(705f, 826f)
                quadTo(700f, 824f, 695f, 819f)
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
                lineTo(737f, 819f)
                quadTo(732f, 824f, 727f, 826f)
                quadTo(722f, 828f, 716f, 828f)
                quadTo(710f, 828f, 705f, 826f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 427f)
                quadTo(880f, 440f, 871.5f, 448f)
                quadTo(863f, 456f, 850f, 456f)
                quadTo(837f, 456f, 828.5f, 447.5f)
                quadTo(820f, 439f, 820f, 426f)
                lineTo(820f, 329f)
                lineTo(140f, 329f)
                lineTo(140f, 458f)
                lineTo(523f, 458f)
                quadTo(535f, 458f, 539f, 469.5f)
                quadTo(543f, 481f, 533f, 489f)
                quadTo(488f, 528f, 462f, 582.5f)
                quadTo(436f, 637f, 436f, 700f)
                quadTo(436f, 717f, 437.5f, 733.5f)
                quadTo(439f, 750f, 443f, 766f)
                quadTo(446f, 779f, 438.5f, 789.5f)
                quadTo(431f, 800f, 418f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _CreditCardHeart!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardHeart: ImageVector? = null
