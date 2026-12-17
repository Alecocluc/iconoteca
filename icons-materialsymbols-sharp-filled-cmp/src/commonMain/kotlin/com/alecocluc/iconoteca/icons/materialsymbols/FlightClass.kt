package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FlightClass: ImageVector
    get() {
        if (_FlightClass != null) {
            return _FlightClass!!
        }
        _FlightClass = ImageVector.Builder(
            name = "FlightClass",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 520f)
                lineTo(480f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 520f)
                lineTo(480f, 520f)
                close()
                moveTo(720f, 720f)
                lineTo(320f, 720f)
                lineTo(200f, 317f)
                lineTo(200f, 160f)
                lineTo(260f, 160f)
                lineTo(260f, 308f)
                lineTo(365f, 660f)
                lineTo(720f, 660f)
                lineTo(720f, 720f)
                close()
                moveTo(320f, 840f)
                lineTo(320f, 780f)
                lineTo(720f, 780f)
                lineTo(720f, 840f)
                lineTo(320f, 840f)
                close()
            }
        }.build()
        return _FlightClass!!
    }

@Suppress("ObjectPropertyName")
private var _FlightClass: ImageVector? = null
