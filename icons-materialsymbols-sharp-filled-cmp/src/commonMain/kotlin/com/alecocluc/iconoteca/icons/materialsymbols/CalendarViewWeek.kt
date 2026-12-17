package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CalendarViewWeek: ImageVector
    get() {
        if (_CalendarViewWeek != null) {
            return _CalendarViewWeek!!
        }
        _CalendarViewWeek = ImageVector.Builder(
            name = "CalendarViewWeek",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 800f)
                lineTo(510f, 160f)
                lineTo(665f, 160f)
                lineTo(665f, 800f)
                lineTo(510f, 800f)
                close()
                moveTo(295f, 800f)
                lineTo(295f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 800f)
                lineTo(295f, 800f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(235f, 160f)
                lineTo(235f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(725f, 800f)
                lineTo(725f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(725f, 800f)
                close()
            }
        }.build()
        return _CalendarViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewWeek: ImageVector? = null
