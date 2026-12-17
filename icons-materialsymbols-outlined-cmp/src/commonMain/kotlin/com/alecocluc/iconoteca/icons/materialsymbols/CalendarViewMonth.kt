package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CalendarViewMonth: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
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
                moveTo(326f, 740f)
                lineTo(326f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 740f)
                lineTo(326f, 740f)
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
            }
        }.build()
        return _CalendarViewMonth!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewMonth: ImageVector? = null
