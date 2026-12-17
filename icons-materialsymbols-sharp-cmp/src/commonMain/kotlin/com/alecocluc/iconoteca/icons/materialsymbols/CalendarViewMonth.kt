package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CalendarViewMonth: ImageVector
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
                moveTo(140f, 450f)
                lineTo(326f, 450f)
                lineTo(326f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 450f)
                close()
                moveTo(386f, 450f)
                lineTo(574f, 450f)
                lineTo(574f, 220f)
                lineTo(386f, 220f)
                lineTo(386f, 450f)
                close()
                moveTo(634f, 450f)
                lineTo(820f, 450f)
                lineTo(820f, 220f)
                lineTo(634f, 220f)
                lineTo(634f, 450f)
                close()
                moveTo(140f, 740f)
                lineTo(326f, 740f)
                lineTo(326f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 740f)
                close()
                moveTo(386f, 740f)
                lineTo(574f, 740f)
                lineTo(574f, 510f)
                lineTo(386f, 510f)
                lineTo(386f, 740f)
                close()
                moveTo(634f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 510f)
                lineTo(634f, 510f)
                lineTo(634f, 740f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _CalendarViewMonth!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewMonth: ImageVector? = null
