package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ClockArrowUp: ImageVector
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
                moveTo(129f, 683.94f)
                quadTo(43f, 597.88f, 43f, 474.94f)
                quadTo(43f, 352f, 129.06f, 266f)
                quadTo(215.12f, 180f, 338.06f, 180f)
                quadTo(461f, 180f, 547f, 266.06f)
                quadTo(633f, 352.12f, 633f, 475.06f)
                quadTo(633f, 598f, 546.94f, 684f)
                quadTo(460.88f, 770f, 337.94f, 770f)
                quadTo(215f, 770f, 129f, 683.94f)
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
                moveTo(504.5f, 641.69f)
                quadTo(573f, 573.38f, 573f, 475.19f)
                quadTo(573f, 377f, 504.69f, 308.5f)
                quadTo(436.38f, 240f, 338.19f, 240f)
                quadTo(240f, 240f, 171.5f, 308.31f)
                quadTo(103f, 376.62f, 103f, 474.81f)
                quadTo(103f, 573f, 171.31f, 641.5f)
                quadTo(239.62f, 710f, 337.81f, 710f)
                quadTo(436f, 710f, 504.5f, 641.69f)
                close()
                moveTo(421f, 606f)
                lineTo(462f, 565f)
                lineTo(368f, 471f)
                lineTo(368f, 322f)
                lineTo(308f, 322f)
                lineTo(308f, 494f)
                lineTo(421f, 606f)
                close()
                moveTo(338f, 475f)
                close()
            }
        }.build()
        return _ClockArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowUp: ImageVector? = null
