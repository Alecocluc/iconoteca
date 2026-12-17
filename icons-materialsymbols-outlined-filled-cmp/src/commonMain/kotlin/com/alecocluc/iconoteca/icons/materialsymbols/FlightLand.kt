package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlightLand: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(753f, 631f)
                lineTo(120f, 450f)
                lineTo(120f, 172f)
                lineTo(199f, 194f)
                lineTo(249f, 338f)
                lineTo(413f, 385f)
                lineTo(377f, 30f)
                lineTo(474f, 58f)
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
