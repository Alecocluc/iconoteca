package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ClockArrowDown: ImageVector
    get() {
        if (_ClockArrowDown != null) {
            return _ClockArrowDown!!
        }
        _ClockArrowDown = ImageVector.Builder(
            name = "ClockArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(129f, 684f)
                quadTo(43f, 598f, 43f, 475f)
                quadTo(43f, 352f, 129f, 266f)
                quadTo(215f, 180f, 338f, 180f)
                quadTo(461f, 180f, 547f, 266f)
                quadTo(633f, 352f, 633f, 475f)
                quadTo(633f, 598f, 547f, 684f)
                quadTo(461f, 770f, 338f, 770f)
                quadTo(215f, 770f, 129f, 684f)
                close()
                moveTo(368f, 471f)
                lineTo(368f, 352f)
                quadTo(368f, 339f, 359.5f, 330.5f)
                quadTo(351f, 322f, 338f, 322f)
                quadTo(325f, 322f, 316.5f, 330.5f)
                quadTo(308f, 339f, 308f, 352f)
                lineTo(308f, 482f)
                quadTo(308f, 488f, 310f, 493f)
                quadTo(312f, 498f, 317f, 503f)
                lineTo(400f, 586f)
                quadTo(408f, 594f, 420.5f, 594f)
                quadTo(433f, 594f, 441f, 586f)
                quadTo(449f, 578f, 449f, 565f)
                quadTo(449f, 552f, 441f, 544f)
                lineTo(368f, 471f)
                close()
                moveTo(770f, 779f)
                lineTo(683f, 691f)
                quadTo(674f, 682f, 674f, 670f)
                quadTo(674f, 658f, 683f, 649f)
                quadTo(692f, 640f, 704f, 640f)
                quadTo(716f, 640f, 725f, 649f)
                lineTo(761f, 685f)
                lineTo(761f, 190f)
                quadTo(761f, 177f, 769.5f, 168.5f)
                quadTo(778f, 160f, 791f, 160f)
                quadTo(804f, 160f, 812.5f, 168.5f)
                quadTo(821f, 177f, 821f, 190f)
                lineTo(821f, 686f)
                lineTo(858f, 649f)
                quadTo(867f, 640f, 879f, 640f)
                quadTo(891f, 640f, 900f, 649f)
                quadTo(909f, 658f, 909f, 670f)
                quadTo(909f, 682f, 900f, 691f)
                lineTo(813f, 779f)
                quadTo(804f, 788f, 791.5f, 788f)
                quadTo(779f, 788f, 770f, 779f)
                close()
            }
        }.build()
        return _ClockArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowDown: ImageVector? = null
