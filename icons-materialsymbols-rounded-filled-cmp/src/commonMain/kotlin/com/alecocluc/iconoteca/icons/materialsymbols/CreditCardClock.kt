package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CreditCardClock: ImageVector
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
                moveTo(731f, 700f)
                lineTo(731f, 587f)
                quadTo(731f, 579f, 725.5f, 573.5f)
                quadTo(720f, 568f, 712f, 568f)
                quadTo(704f, 568f, 698f, 574f)
                quadTo(692f, 580f, 692f, 588f)
                lineTo(692f, 702f)
                quadTo(692f, 708f, 694f, 713f)
                quadTo(696f, 718f, 700f, 723f)
                lineTo(784f, 809f)
                quadTo(790f, 815f, 798f, 815f)
                quadTo(806f, 815f, 812f, 809f)
                quadTo(818f, 803f, 818f, 795f)
                quadTo(818f, 787f, 812f, 781f)
                lineTo(731f, 700f)
                close()
                moveTo(720f, 925f)
                quadTo(627f, 925f, 561.5f, 860f)
                quadTo(496f, 795f, 496f, 702f)
                quadTo(496f, 609f, 561.5f, 543.5f)
                quadTo(627f, 478f, 720f, 478f)
                quadTo(813f, 478f, 878f, 543.5f)
                quadTo(943f, 609f, 943f, 702f)
                quadTo(943f, 795f, 878f, 860f)
                quadTo(813f, 925f, 720f, 925f)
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
        return _CreditCardClock!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardClock: ImageVector? = null
