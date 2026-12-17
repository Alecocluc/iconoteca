package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlightLand: ImageVector
    get() {
        if (_FlightLand != null) {
            return _FlightLand!!
        }
        _FlightLand = ImageVector.Builder(
            name = "FlightLand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                quadTo(120f, 797f, 128.5f, 788.5f)
                quadTo(137f, 780f, 150f, 780f)
                lineTo(810f, 780f)
                quadTo(823f, 780f, 831.5f, 788.5f)
                quadTo(840f, 797f, 840f, 810f)
                quadTo(840f, 823f, 831.5f, 831.5f)
                quadTo(823f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(753f, 631f)
                lineTo(164f, 462f)
                quadTo(144f, 457f, 132f, 441f)
                quadTo(120f, 425f, 120f, 405f)
                lineTo(120f, 216f)
                quadTo(120f, 199f, 133.5f, 189f)
                quadTo(147f, 179f, 163f, 184f)
                lineTo(182f, 189f)
                quadTo(190f, 191f, 196f, 197f)
                quadTo(202f, 203f, 205f, 211f)
                lineTo(249f, 338f)
                lineTo(413f, 385f)
                lineTo(383f, 91f)
                quadTo(381f, 69f, 398f, 55f)
                quadTo(415f, 41f, 436f, 47f)
                lineTo(453f, 52f)
                quadTo(463f, 55f, 470.5f, 61.5f)
                quadTo(478f, 68f, 481f, 78f)
                lineTo(606f, 441f)
                lineTo(789f, 493f)
                quadTo(811f, 500f, 825.5f, 518.5f)
                quadTo(840f, 537f, 840f, 562f)
                quadTo(840f, 594f, 814.5f, 618f)
                quadTo(789f, 642f, 753f, 631f)
                close()
            }
        }.build()
        return _FlightLand!!
    }

@Suppress("ObjectPropertyName")
private var _FlightLand: ImageVector? = null
