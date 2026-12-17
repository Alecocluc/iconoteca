package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CalendarMonth: ImageVector
    get() {
        if (_CalendarMonth != null) {
            return _CalendarMonth!!
        }
        _CalendarMonth = ImageVector.Builder(
            name = "CalendarMonth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 560f)
                lineTo(440f, 480f)
                lineTo(520f, 480f)
                lineTo(520f, 560f)
                lineTo(440f, 560f)
                close()
                moveTo(280f, 560f)
                lineTo(280f, 480f)
                lineTo(360f, 480f)
                lineTo(360f, 560f)
                lineTo(280f, 560f)
                close()
                moveTo(600f, 560f)
                lineTo(600f, 480f)
                lineTo(680f, 480f)
                lineTo(680f, 560f)
                lineTo(600f, 560f)
                close()
                moveTo(440f, 720f)
                lineTo(440f, 640f)
                lineTo(520f, 640f)
                lineTo(520f, 720f)
                lineTo(440f, 720f)
                close()
                moveTo(280f, 720f)
                lineTo(280f, 640f)
                lineTo(360f, 640f)
                lineTo(360f, 720f)
                lineTo(280f, 720f)
                close()
                moveTo(600f, 720f)
                lineTo(600f, 640f)
                lineTo(680f, 640f)
                lineTo(680f, 720f)
                lineTo(600f, 720f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 80f)
                lineTo(715f, 80f)
                lineTo(715f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
            }
        }.build()
        return _CalendarMonth!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMonth: ImageVector? = null
