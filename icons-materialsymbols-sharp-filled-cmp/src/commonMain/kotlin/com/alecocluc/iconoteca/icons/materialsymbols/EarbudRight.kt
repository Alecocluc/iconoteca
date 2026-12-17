package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EarbudRight: ImageVector
    get() {
        if (_EarbudRight != null) {
            return _EarbudRight!!
        }
        _EarbudRight = ImageVector.Builder(
            name = "EarbudRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(486f, 880f)
                lineTo(486f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 469f)
                lineTo(717f, 469f)
                lineTo(717f, 880f)
                lineTo(486f, 880f)
                close()
                moveTo(356f, 551f)
                quadTo(257.67f, 551f, 188.83f, 482.24f)
                quadTo(120f, 413.47f, 120f, 315.24f)
                quadTo(120f, 217f, 188.83f, 148.5f)
                quadTo(257.67f, 80f, 356f, 80f)
                lineTo(386f, 80f)
                lineTo(386f, 551f)
                lineTo(356f, 551f)
                close()
            }
        }.build()
        return _EarbudRight!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudRight: ImageVector? = null
