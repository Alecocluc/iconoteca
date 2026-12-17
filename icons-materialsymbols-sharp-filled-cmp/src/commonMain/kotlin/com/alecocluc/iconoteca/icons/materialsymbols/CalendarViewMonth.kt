package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CalendarViewMonth: ImageVector
    get() {
        if (_CalendarViewMonth != null) {
            return _CalendarViewMonth!!
        }
        _CalendarViewMonth = ImageVector.Builder(
            name = "CalendarViewMonth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 465f)
                lineTo(80f, 160f)
                lineTo(327f, 160f)
                lineTo(327f, 465f)
                lineTo(80f, 465f)
                close()
                moveTo(357f, 465f)
                lineTo(357f, 160f)
                lineTo(603f, 160f)
                lineTo(603f, 465f)
                lineTo(357f, 465f)
                close()
                moveTo(633f, 465f)
                lineTo(633f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 465f)
                lineTo(633f, 465f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 495f)
                lineTo(327f, 495f)
                lineTo(327f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(357f, 800f)
                lineTo(357f, 495f)
                lineTo(603f, 495f)
                lineTo(603f, 800f)
                lineTo(357f, 800f)
                close()
                moveTo(633f, 800f)
                lineTo(633f, 495f)
                lineTo(880f, 495f)
                lineTo(880f, 800f)
                lineTo(633f, 800f)
                close()
            }
        }.build()
        return _CalendarViewMonth!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewMonth: ImageVector? = null
