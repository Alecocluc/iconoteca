package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineSeatLegroomReduced: ImageVector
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
                moveTo(627f, 840f)
                quadTo(599.57f, 840f, 580.29f, 817f)
                quadTo(561f, 794f, 568f, 768f)
                lineTo(623f, 550f)
                lineTo(320f, 550f)
                quadTo(291.13f, 550f, 270.56f, 529.44f)
                quadTo(250f, 508.87f, 250f, 480f)
                lineTo(250f, 150f)
                quadTo(250f, 137.25f, 258.63f, 128.62f)
                quadTo(267.25f, 120f, 280f, 120f)
                lineTo(440f, 120f)
                quadTo(452.75f, 120f, 461.38f, 128.62f)
                quadTo(470f, 137.25f, 470f, 150f)
                lineTo(470f, 370f)
                lineTo(700f, 370f)
                quadTo(730f, 370f, 748f, 393.5f)
                quadTo(766f, 417f, 758f, 446f)
                lineTo(674f, 740f)
                lineTo(748f, 740f)
                quadTo(770.65f, 740f, 785.32f, 753.75f)
                quadTo(800f, 767.5f, 800f, 790f)
                quadTo(800f, 812.5f, 786.25f, 826.25f)
                quadTo(772.5f, 840f, 750f, 840f)
                lineTo(627f, 840f)
                close()
                moveTo(180f, 680f)
                quadTo(155.25f, 680f, 137.63f, 662.37f)
                quadTo(120f, 644.75f, 120f, 620f)
                lineTo(120f, 150f)
                quadTo(120f, 137.25f, 128.68f, 128.62f)
                quadTo(137.35f, 120f, 150.18f, 120f)
                quadTo(163f, 120f, 171.5f, 128.62f)
                quadTo(180f, 137.25f, 180f, 150f)
                lineTo(180f, 620f)
                lineTo(450f, 620f)
                quadTo(462.75f, 620f, 471.38f, 628.68f)
                quadTo(480f, 637.35f, 480f, 650.18f)
                quadTo(480f, 663f, 471.38f, 671.5f)
                quadTo(462.75f, 680f, 450f, 680f)
                lineTo(180f, 680f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomReduced!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomReduced: ImageVector? = null
