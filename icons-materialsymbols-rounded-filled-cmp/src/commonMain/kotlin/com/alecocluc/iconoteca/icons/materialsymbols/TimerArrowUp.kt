package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TimerArrowUp: ImageVector
    get() {
        if (_TimerArrowUp != null) {
            return _TimerArrowUp!!
        }
        _TimerArrowUp = ImageVector.Builder(
            name = "TimerArrowUp",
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
                moveTo(762f, 274f)
                lineTo(725f, 311f)
                quadTo(716f, 320f, 704f, 320f)
                quadTo(692f, 320f, 683f, 311f)
                quadTo(674f, 302f, 674f, 290f)
                quadTo(674f, 278f, 683f, 269f)
                lineTo(770f, 182f)
                quadTo(779f, 173f, 791.5f, 173f)
                quadTo(804f, 173f, 813f, 182f)
                lineTo(900f, 269f)
                quadTo(909f, 278f, 909f, 290f)
                quadTo(909f, 302f, 900f, 311f)
                quadTo(891f, 320f, 879f, 320f)
                quadTo(867f, 320f, 858f, 311f)
                lineTo(822f, 275f)
                lineTo(822f, 770f)
                quadTo(822f, 783f, 813.5f, 791.5f)
                quadTo(805f, 800f, 792f, 800f)
                quadTo(779f, 800f, 770.5f, 791.5f)
                quadTo(762f, 783f, 762f, 770f)
                lineTo(762f, 274f)
                close()
            }
        }.build()
        return _TimerArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _TimerArrowUp: ImageVector? = null
