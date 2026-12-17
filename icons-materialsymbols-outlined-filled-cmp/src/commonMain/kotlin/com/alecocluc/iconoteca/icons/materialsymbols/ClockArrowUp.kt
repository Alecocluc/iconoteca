package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ClockArrowUp: ImageVector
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
                moveTo(762f, 800f)
                lineTo(762f, 274f)
                lineTo(705f, 331f)
                lineTo(663f, 289f)
                lineTo(792f, 160f)
                lineTo(920f, 289f)
                lineTo(878f, 331f)
                lineTo(822f, 275f)
                lineTo(822f, 800f)
                lineTo(762f, 800f)
                close()
                moveTo(421f, 606f)
                lineTo(462f, 565f)
                lineTo(368f, 471f)
                lineTo(368f, 322f)
                lineTo(308f, 322f)
                lineTo(308f, 494f)
                lineTo(421f, 606f)
                close()
            }
        }.build()
        return _ClockArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowUp: ImageVector? = null
