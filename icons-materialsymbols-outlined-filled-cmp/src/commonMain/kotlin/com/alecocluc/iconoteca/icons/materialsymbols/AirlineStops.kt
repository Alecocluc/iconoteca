package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirlineStops: ImageVector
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
                moveTo(370f, 760f)
                lineTo(370f, 700f)
                lineTo(450f, 700f)
                quadTo(442f, 546f, 337f, 438f)
                quadTo(232f, 330f, 80f, 330f)
                lineTo(80f, 270f)
                quadTo(215f, 270f, 323.5f, 348f)
                quadTo(432f, 426f, 480f, 553f)
                quadTo(515f, 457f, 582.5f, 383f)
                quadTo(650f, 309f, 740f, 260f)
                lineTo(580f, 260f)
                lineTo(580f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 460f)
                lineTo(780f, 460f)
                lineTo(780f, 307f)
                quadTo(666f, 366f, 592f, 469f)
                quadTo(518f, 572f, 510f, 700f)
                lineTo(590f, 700f)
                lineTo(590f, 760f)
                lineTo(370f, 760f)
                close()
            }
        }.build()
        return _AirlineStops!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineStops: ImageVector? = null
