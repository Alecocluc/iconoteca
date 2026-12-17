package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineStops: ImageVector
    get() {
        if (_AirlineStops != null) {
            return _AirlineStops!!
        }
        _AirlineStops = ImageVector.Builder(
            name = "AirlineStops",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 700f)
                quadTo(442f, 556f, 348f, 451f)
                quadTo(254f, 346f, 116f, 332f)
                quadTo(102f, 330f, 91f, 322f)
                quadTo(80f, 314f, 80f, 300f)
                quadTo(80f, 287f, 89.5f, 278.5f)
                quadTo(99f, 270f, 112f, 271f)
                quadTo(237f, 281f, 336f, 357.5f)
                quadTo(435f, 434f, 480f, 553f)
                quadTo(515f, 457f, 582.5f, 383f)
                quadTo(650f, 309f, 740f, 260f)
                lineTo(610f, 260f)
                quadTo(597f, 260f, 588.5f, 251.5f)
                quadTo(580f, 243f, 580f, 230f)
                quadTo(580f, 217f, 588.5f, 208.5f)
                quadTo(597f, 200f, 610f, 200f)
                lineTo(810f, 200f)
                quadTo(823f, 200f, 831.5f, 208.5f)
                quadTo(840f, 217f, 840f, 230f)
                lineTo(840f, 430f)
                quadTo(840f, 443f, 831.5f, 451.5f)
                quadTo(823f, 460f, 810f, 460f)
                quadTo(797f, 460f, 788.5f, 451.5f)
                quadTo(780f, 443f, 780f, 430f)
                lineTo(780f, 307f)
                quadTo(666f, 366f, 592f, 469f)
                quadTo(518f, 572f, 510f, 700f)
                lineTo(560f, 700f)
                quadTo(573f, 700f, 581.5f, 708.5f)
                quadTo(590f, 717f, 590f, 730f)
                quadTo(590f, 743f, 581.5f, 751.5f)
                quadTo(573f, 760f, 560f, 760f)
                lineTo(400f, 760f)
                quadTo(387f, 760f, 378.5f, 751.5f)
                quadTo(370f, 743f, 370f, 730f)
                quadTo(370f, 717f, 378.5f, 708.5f)
                quadTo(387f, 700f, 400f, 700f)
                lineTo(450f, 700f)
                close()
            }
        }.build()
        return _AirlineStops!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineStops: ImageVector? = null
