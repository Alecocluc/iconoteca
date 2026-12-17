package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AirlineSeatLegroomReduced: ImageVector
    get() {
        if (_AirlineSeatLegroomReduced != null) {
            return _AirlineSeatLegroomReduced!!
        }
        _AirlineSeatLegroomReduced = ImageVector.Builder(
            name = "AirlineSeatLegroomReduced",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(577f, 840f)
                lineTo(577f, 731f)
                lineTo(623f, 550f)
                lineTo(250f, 550f)
                lineTo(250f, 120f)
                lineTo(470f, 120f)
                lineTo(470f, 370f)
                lineTo(740f, 370f)
                lineTo(769f, 408f)
                lineTo(674f, 740f)
                lineTo(800f, 740f)
                lineTo(800f, 840f)
                lineTo(577f, 840f)
                close()
                moveTo(480f, 680f)
                lineTo(120f, 680f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 620f)
                lineTo(480f, 620f)
                lineTo(480f, 680f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomReduced!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomReduced: ImageVector? = null
