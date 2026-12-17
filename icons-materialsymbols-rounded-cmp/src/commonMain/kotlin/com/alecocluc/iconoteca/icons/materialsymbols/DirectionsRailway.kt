package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DirectionsRailway: ImageVector
    get() {
        if (_DirectionsRailway != null) {
            return _DirectionsRailway!!
        }
        _DirectionsRailway = ImageVector.Builder(
            name = "DirectionsRailway",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 620f)
                lineTo(160f, 240f)
                quadTo(160f, 157f, 237f, 118.5f)
                quadTo(314f, 80f, 480f, 80f)
                quadTo(652f, 80f, 726f, 117f)
                quadTo(800f, 154f, 800f, 240f)
                lineTo(800f, 620f)
                quadTo(800f, 679f, 759.5f, 719.5f)
                quadTo(719f, 760f, 660f, 760f)
                lineTo(739f, 813f)
                quadTo(748f, 819f, 744.5f, 829.5f)
                quadTo(741f, 840f, 730f, 840f)
                lineTo(230f, 840f)
                quadTo(219f, 840f, 215.5f, 829.5f)
                quadTo(212f, 819f, 221f, 813f)
                lineTo(300f, 760f)
                quadTo(241f, 760f, 200.5f, 719.5f)
                quadTo(160f, 679f, 160f, 620f)
                close()
                moveTo(220f, 415f)
                lineTo(740f, 415f)
                lineTo(740f, 260f)
                lineTo(220f, 260f)
                lineTo(220f, 415f)
                close()
                moveTo(660f, 475f)
                lineTo(220f, 475f)
                lineTo(740f, 475f)
                lineTo(660f, 475f)
                close()
                moveTo(519f, 629f)
                quadTo(535f, 613f, 535f, 590f)
                quadTo(535f, 567f, 519f, 551f)
                quadTo(503f, 535f, 480f, 535f)
                quadTo(457f, 535f, 441f, 551f)
                quadTo(425f, 567f, 425f, 590f)
                quadTo(425f, 613f, 441f, 629f)
                quadTo(457f, 645f, 480f, 645f)
                quadTo(503f, 645f, 519f, 629f)
                close()
                moveTo(300f, 705f)
                lineTo(660f, 705f)
                quadTo(694f, 705f, 717f, 680f)
                quadTo(740f, 655f, 740f, 620f)
                lineTo(740f, 475f)
                lineTo(220f, 475f)
                lineTo(220f, 620f)
                quadTo(220f, 655f, 243f, 680f)
                quadTo(266f, 705f, 300f, 705f)
                close()
                moveTo(480f, 140f)
                quadTo(360f, 140f, 307f, 155.5f)
                quadTo(254f, 171f, 231f, 200f)
                lineTo(732f, 200f)
                quadTo(714f, 173f, 655.5f, 156.5f)
                quadTo(597f, 140f, 480f, 140f)
                close()
                moveTo(480f, 200f)
                lineTo(732f, 200f)
                lineTo(231f, 200f)
                lineTo(480f, 200f)
                close()
            }
        }.build()
        return _DirectionsRailway!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsRailway: ImageVector? = null
