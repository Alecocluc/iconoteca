package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CalendarViewDay: ImageVector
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
                moveTo(180f, 677f)
                quadTo(155f, 677f, 137.5f, 659.5f)
                quadTo(120f, 642f, 120f, 617f)
                lineTo(120f, 343f)
                quadTo(120f, 318f, 137.5f, 300.5f)
                quadTo(155f, 283f, 180f, 283f)
                lineTo(780f, 283f)
                quadTo(805f, 283f, 822.5f, 300.5f)
                quadTo(840f, 318f, 840f, 343f)
                lineTo(840f, 617f)
                quadTo(840f, 642f, 822.5f, 659.5f)
                quadTo(805f, 677f, 780f, 677f)
                lineTo(180f, 677f)
                close()
                moveTo(149f, 180f)
                quadTo(137f, 180f, 128.5f, 171f)
                quadTo(120f, 162f, 120f, 150f)
                quadTo(120f, 137f, 128.5f, 128.5f)
                quadTo(137f, 120f, 150f, 120f)
                lineTo(811f, 120f)
                quadTo(823f, 120f, 831.5f, 129f)
                quadTo(840f, 138f, 840f, 150f)
                quadTo(840f, 163f, 831.5f, 171.5f)
                quadTo(823f, 180f, 810f, 180f)
                lineTo(149f, 180f)
                close()
                moveTo(149f, 840f)
                quadTo(137f, 840f, 128.5f, 831f)
                quadTo(120f, 822f, 120f, 810f)
                quadTo(120f, 797f, 128.5f, 788.5f)
                quadTo(137f, 780f, 150f, 780f)
                lineTo(811f, 780f)
                quadTo(823f, 780f, 831.5f, 789f)
                quadTo(840f, 798f, 840f, 810f)
                quadTo(840f, 823f, 831.5f, 831.5f)
                quadTo(823f, 840f, 810f, 840f)
                lineTo(149f, 840f)
                close()
            }
        }.build()
        return _CalendarViewDay!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewDay: ImageVector? = null
