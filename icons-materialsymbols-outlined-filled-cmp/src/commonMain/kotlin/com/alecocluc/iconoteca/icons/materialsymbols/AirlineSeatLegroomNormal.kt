package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirlineSeatLegroomNormal: ImageVector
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
                lineTo(320f, 550f)
                quadTo(291.13f, 550f, 270.56f, 529.44f)
                quadTo(250f, 508.87f, 250f, 480f)
                lineTo(250f, 120f)
                lineTo(470f, 120f)
                lineTo(470f, 370f)
                lineTo(690f, 370f)
                quadTo(718.88f, 370f, 739.44f, 390.56f)
                quadTo(760f, 411.12f, 760f, 440f)
                lineTo(760f, 740f)
                lineTo(830f, 740f)
                quadTo(851f, 740f, 865.5f, 754.5f)
                quadTo(880f, 769f, 880f, 790f)
                quadTo(880f, 811f, 865.5f, 825.5f)
                quadTo(851f, 840f, 830f, 840f)
                lineTo(660f, 840f)
                close()
                moveTo(560f, 680f)
                lineTo(180f, 680f)
                quadTo(155.25f, 680f, 137.63f, 662.37f)
                quadTo(120f, 644.75f, 120f, 620f)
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
