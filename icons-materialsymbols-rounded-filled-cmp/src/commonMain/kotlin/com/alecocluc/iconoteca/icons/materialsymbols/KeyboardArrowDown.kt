package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardArrowDown: ImageVector
    get() {
        if (_KeyboardArrowDown != null) {
            return _KeyboardArrowDown!!
        }
        _KeyboardArrowDown = ImageVector.Builder(
            name = "KeyboardArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469f, 602f)
                quadTo(464f, 600f, 459f, 595f)
                lineTo(261f, 397f)
                quadTo(252f, 388f, 252.5f, 375.5f)
                quadTo(253f, 363f, 262f, 354f)
                quadTo(271f, 345f, 283.5f, 345f)
                quadTo(296f, 345f, 305f, 354f)
                lineTo(480f, 530f)
                lineTo(656f, 354f)
                quadTo(665f, 345f, 677f, 345.5f)
                quadTo(689f, 346f, 698f, 355f)
                quadTo(707f, 364f, 707f, 376.5f)
                quadTo(707f, 389f, 698f, 398f)
                lineTo(501f, 595f)
                quadTo(496f, 600f, 491f, 602f)
                quadTo(486f, 604f, 480f, 604f)
                quadTo(474f, 604f, 469f, 602f)
                close()
            }
        }.build()
        return _KeyboardArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowDown: ImageVector? = null
