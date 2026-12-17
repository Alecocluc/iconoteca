package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AirlineSeatLegroomNormal: ImageVector
    get() {
        if (_AirlineSeatLegroomNormal != null) {
            return _AirlineSeatLegroomNormal!!
        }
        _AirlineSeatLegroomNormal = ImageVector.Builder(
            name = "AirlineSeatLegroomNormal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 840f)
                lineTo(660f, 550f)
                lineTo(250f, 550f)
                lineTo(250f, 120f)
                lineTo(470f, 120f)
                lineTo(470f, 370f)
                lineTo(760f, 370f)
                lineTo(760f, 740f)
                lineTo(880f, 740f)
                lineTo(880f, 840f)
                lineTo(660f, 840f)
                close()
                moveTo(560f, 680f)
                lineTo(120f, 680f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 620f)
                lineTo(560f, 620f)
                lineTo(560f, 680f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomNormal!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomNormal: ImageVector? = null
