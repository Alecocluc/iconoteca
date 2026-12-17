package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CalendarAddOn: ImageVector
    get() {
        if (_CalendarAddOn != null) {
            return _CalendarAddOn!!
        }
        _CalendarAddOn = ImageVector.Builder(
            name = "CalendarAddOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 880f)
                lineTo(700f, 760f)
                lineTo(580f, 760f)
                lineTo(580f, 700f)
                lineTo(700f, 700f)
                lineTo(700f, 580f)
                lineTo(760f, 580f)
                lineTo(760f, 700f)
                lineTo(880f, 700f)
                lineTo(880f, 760f)
                lineTo(760f, 760f)
                lineTo(760f, 880f)
                lineTo(700f, 880f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(570f, 140f)
                lineTo(570f, 80f)
                lineTo(635f, 80f)
                lineTo(635f, 140f)
                lineTo(760f, 140f)
                lineTo(760f, 502f)
                quadTo(745f, 500f, 730f, 500f)
                quadTo(715f, 500f, 700f, 502f)
                lineTo(700f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 740f)
                lineTo(500f, 740f)
                quadTo(500f, 755f, 503f, 770f)
                quadTo(506f, 785f, 511f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(180f, 330f)
                lineTo(700f, 330f)
                lineTo(700f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
            }
        }.build()
        return _CalendarAddOn!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarAddOn: ImageVector? = null
