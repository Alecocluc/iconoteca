package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CalendarViewDay: ImageVector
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
                quadTo(155.25f, 677f, 137.63f, 659.37f)
                quadTo(120f, 641.75f, 120f, 617f)
                lineTo(120f, 343f)
                quadTo(120f, 318.25f, 137.63f, 300.62f)
                quadTo(155.25f, 283f, 180f, 283f)
                lineTo(780f, 283f)
                quadTo(804.75f, 283f, 822.38f, 300.62f)
                quadTo(840f, 318.25f, 840f, 343f)
                lineTo(840f, 617f)
                quadTo(840f, 641.75f, 822.38f, 659.37f)
                quadTo(804.75f, 677f, 780f, 677f)
                lineTo(180f, 677f)
                close()
                moveTo(180f, 617f)
                lineTo(780f, 617f)
                lineTo(780f, 343f)
                lineTo(180f, 343f)
                lineTo(180f, 617f)
                close()
                moveTo(149f, 180f)
                quadTo(137f, 180f, 128.5f, 171f)
                quadTo(120f, 162f, 120f, 149.5f)
                quadTo(120f, 137f, 128.63f, 128.5f)
                quadTo(137.25f, 120f, 150f, 120f)
                lineTo(811f, 120f)
                quadTo(823f, 120f, 831.5f, 129f)
                quadTo(840f, 138f, 840f, 150.5f)
                quadTo(840f, 163f, 831.38f, 171.5f)
                quadTo(822.75f, 180f, 810f, 180f)
                lineTo(149f, 180f)
                close()
                moveTo(149f, 840f)
                quadTo(137f, 840f, 128.5f, 831f)
                quadTo(120f, 822f, 120f, 809.5f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(811f, 780f)
                quadTo(823f, 780f, 831.5f, 789f)
                quadTo(840f, 798f, 840f, 810.5f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(149f, 840f)
                close()
                moveTo(180f, 343f)
                lineTo(180f, 617f)
                lineTo(180f, 343f)
                close()
            }
        }.build()
        return _CalendarViewDay!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewDay: ImageVector? = null
