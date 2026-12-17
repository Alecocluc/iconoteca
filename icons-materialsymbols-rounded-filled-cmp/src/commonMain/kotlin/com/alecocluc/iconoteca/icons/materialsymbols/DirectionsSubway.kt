package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DirectionsSubway: ImageVector
    get() {
        if (_DirectionsSubway != null) {
            return _DirectionsSubway!!
        }
        _DirectionsSubway = ImageVector.Builder(
            name = "DirectionsSubway",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 760f)
                quadTo(241f, 760f, 200.5f, 719.5f)
                quadTo(160f, 679f, 160f, 620f)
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
                close()
                moveTo(220f, 415f)
                lineTo(454f, 415f)
                lineTo(454f, 260f)
                lineTo(220f, 260f)
                lineTo(220f, 415f)
                close()
                moveTo(514f, 415f)
                lineTo(740f, 415f)
                lineTo(740f, 260f)
                lineTo(514f, 260f)
                lineTo(514f, 415f)
                close()
                moveTo(374f, 628.94f)
                quadTo(390f, 612.88f, 390f, 589.94f)
                quadTo(390f, 567f, 373.94f, 551f)
                quadTo(357.88f, 535f, 334.94f, 535f)
                quadTo(312f, 535f, 296f, 551.06f)
                quadTo(280f, 567.12f, 280f, 590.06f)
                quadTo(280f, 613f, 296.06f, 629f)
                quadTo(312.12f, 645f, 335.06f, 645f)
                quadTo(358f, 645f, 374f, 628.94f)
                close()
                moveTo(664f, 628.94f)
                quadTo(680f, 612.88f, 680f, 589.94f)
                quadTo(680f, 567f, 663.94f, 551f)
                quadTo(647.88f, 535f, 624.94f, 535f)
                quadTo(602f, 535f, 586f, 551.06f)
                quadTo(570f, 567.12f, 570f, 590.06f)
                quadTo(570f, 613f, 586.06f, 629f)
                quadTo(602.12f, 645f, 625.06f, 645f)
                quadTo(648f, 645f, 664f, 628.94f)
                close()
            }
        }.build()
        return _DirectionsSubway!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsSubway: ImageVector? = null
