package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CalendarViewDay: ImageVector
    get() {
        if (_CalendarViewDay != null) {
            return _CalendarViewDay!!
        }
        _CalendarViewDay = ImageVector.Builder(
            name = "CalendarViewDay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 677f)
                lineTo(120f, 283f)
                lineTo(840f, 283f)
                lineTo(840f, 677f)
                lineTo(120f, 677f)
                close()
                moveTo(180f, 617f)
                lineTo(780f, 617f)
                lineTo(780f, 343f)
                lineTo(180f, 343f)
                lineTo(180f, 617f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(180f, 617f)
                lineTo(180f, 343f)
                lineTo(180f, 617f)
                close()
            }
        }.build()
        return _CalendarViewDay!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewDay: ImageVector? = null
