package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirlineSeatLegroomReduced: ImageVector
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
                lineTo(320f, 550f)
                quadTo(291.13f, 550f, 270.56f, 529.44f)
                quadTo(250f, 508.87f, 250f, 480f)
                lineTo(250f, 120f)
                lineTo(470f, 120f)
                lineTo(470f, 370f)
                lineTo(690f, 370f)
                quadTo(719f, 370f, 739f, 390f)
                quadTo(759f, 410f, 760f, 439f)
                lineTo(674f, 740f)
                lineTo(748f, 740f)
                quadTo(770.65f, 740f, 785.32f, 753.75f)
                quadTo(800f, 767.5f, 800f, 790f)
                quadTo(800f, 812.5f, 786.25f, 826.25f)
                quadTo(772.5f, 840f, 750f, 840f)
                lineTo(577f, 840f)
                close()
                moveTo(480f, 680f)
                lineTo(180f, 680f)
                quadTo(155.25f, 680f, 137.63f, 662.37f)
                quadTo(120f, 644.75f, 120f, 620f)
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
