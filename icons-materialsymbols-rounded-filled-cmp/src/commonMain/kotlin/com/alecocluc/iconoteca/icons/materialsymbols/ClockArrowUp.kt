package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ClockArrowUp: ImageVector
    get() {
        if (_ClockArrowUp != null) {
            return _ClockArrowUp!!
        }
        _ClockArrowUp = ImageVector.Builder(
            name = "ClockArrowUp",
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
        return _ClockArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowUp: ImageVector? = null
