package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TimerArrowDown: ImageVector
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
                moveTo(129f, 713.94f)
                quadTo(43f, 627.88f, 43f, 504.94f)
                quadTo(43f, 382f, 129.04f, 296f)
                quadTo(215.08f, 210f, 338f, 210f)
                quadTo(391.08f, 210f, 438.04f, 227f)
                quadTo(485f, 244f, 523f, 275f)
                lineTo(569f, 229f)
                lineTo(611f, 271f)
                lineTo(565f, 317f)
                quadTo(597f, 355f, 615f, 403f)
                quadTo(633f, 451f, 633f, 505f)
                quadTo(633f, 627.92f, 546.94f, 713.96f)
                quadTo(460.88f, 800f, 337.94f, 800f)
                quadTo(215f, 800f, 129f, 713.94f)
                close()
                moveTo(792f, 800f)
                lineTo(663f, 671f)
                lineTo(705f, 629f)
                lineTo(762f, 686f)
                lineTo(762f, 160f)
                lineTo(822f, 160f)
                lineTo(822f, 685f)
                lineTo(878f, 629f)
                lineTo(920f, 671f)
                lineTo(792f, 800f)
                close()
                moveTo(246f, 140f)
                lineTo(246f, 80f)
                lineTo(430f, 80f)
                lineTo(430f, 140f)
                lineTo(246f, 140f)
                close()
                moveTo(504.5f, 671.69f)
                quadTo(573f, 603.38f, 573f, 505.19f)
                quadTo(573f, 407f, 504.69f, 338.5f)
                quadTo(436.38f, 270f, 338.19f, 270f)
                quadTo(240f, 270f, 171.5f, 338.31f)
                quadTo(103f, 406.62f, 103f, 504.81f)
                quadTo(103f, 603f, 171.31f, 671.5f)
                quadTo(239.62f, 740f, 337.81f, 740f)
                quadTo(436f, 740f, 504.5f, 671.69f)
                close()
                moveTo(308f, 532f)
                lineTo(368f, 532f)
                lineTo(368f, 349f)
                lineTo(308f, 349f)
                lineTo(308f, 532f)
                close()
                moveTo(338f, 505f)
                close()
            }
        }.build()
        return _TimerArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _TimerArrowDown: ImageVector? = null
