package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TimerArrowDown: ImageVector
    get() {
        if (_TimerArrowDown != null) {
            return _TimerArrowDown!!
        }
        _TimerArrowDown = ImageVector.Builder(
            name = "TimerArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(129f, 714f)
                quadTo(43f, 628f, 43f, 505f)
                quadTo(43f, 382f, 129f, 296f)
                quadTo(215f, 210f, 338f, 210f)
                quadTo(391f, 210f, 438f, 227f)
                quadTo(485f, 244f, 523f, 275f)
                lineTo(548f, 250f)
                quadTo(557f, 241f, 569f, 241f)
                quadTo(581f, 241f, 590f, 250f)
                quadTo(599f, 259f, 598.5f, 271f)
                quadTo(598f, 283f, 590f, 292f)
                lineTo(565f, 317f)
                quadTo(597f, 355f, 615f, 403f)
                quadTo(633f, 451f, 633f, 505f)
                quadTo(633f, 628f, 547f, 714f)
                quadTo(461f, 800f, 338f, 800f)
                quadTo(215f, 800f, 129f, 714f)
                close()
                moveTo(276f, 140f)
                quadTo(263f, 140f, 254.5f, 131.5f)
                quadTo(246f, 123f, 246f, 110f)
                quadTo(246f, 97f, 254.5f, 88.5f)
                quadTo(263f, 80f, 276f, 80f)
                lineTo(400f, 80f)
                quadTo(413f, 80f, 421.5f, 88.5f)
                quadTo(430f, 97f, 430f, 110f)
                quadTo(430f, 123f, 421.5f, 131.5f)
                quadTo(413f, 140f, 400f, 140f)
                lineTo(276f, 140f)
                close()
                moveTo(359.5f, 523.5f)
                quadTo(368f, 515f, 368f, 502f)
                lineTo(368f, 379f)
                quadTo(368f, 366f, 359.5f, 357.5f)
                quadTo(351f, 349f, 338f, 349f)
                quadTo(325f, 349f, 316.5f, 357.5f)
                quadTo(308f, 366f, 308f, 379f)
                lineTo(308f, 502f)
                quadTo(308f, 515f, 316.5f, 523.5f)
                quadTo(325f, 532f, 338f, 532f)
                quadTo(351f, 532f, 359.5f, 523.5f)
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
        return _TimerArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _TimerArrowDown: ImageVector? = null
