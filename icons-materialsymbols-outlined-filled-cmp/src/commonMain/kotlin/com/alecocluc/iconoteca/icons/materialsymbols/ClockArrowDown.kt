package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ClockArrowDown: ImageVector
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
                moveTo(792f, 800f)
                lineTo(663f, 671f)
                lineTo(705f, 629f)
                lineTo(761f, 685f)
                lineTo(761f, 160f)
                lineTo(821f, 160f)
                lineTo(821f, 686f)
                lineTo(878f, 629f)
                lineTo(920f, 671f)
                lineTo(792f, 800f)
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
        return _ClockArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowDown: ImageVector? = null
