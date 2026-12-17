package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Detector: ImageVector
    get() {
        if (_Detector != null) {
            return _Detector!!
        }
        _Detector = ImageVector.Builder(
            name = "Detector",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311.5f, 807f)
                quadTo(231f, 774f, 169f, 711f)
                lineTo(212f, 668f)
                quadTo(266f, 722f, 335f, 751f)
                quadTo(404f, 780f, 480f, 780f)
                quadTo(556f, 780f, 625.5f, 751.5f)
                quadTo(695f, 723f, 749f, 669f)
                lineTo(791f, 711f)
                quadTo(728f, 773f, 648f, 806.5f)
                quadTo(568f, 840f, 480f, 840f)
                quadTo(392f, 840f, 311.5f, 807f)
                close()
                moveTo(480f, 680f)
                quadTo(424f, 680f, 372.5f, 659f)
                quadTo(321f, 638f, 282f, 597f)
                lineTo(324f, 556f)
                quadTo(355f, 588f, 395.5f, 604f)
                quadTo(436f, 620f, 480f, 620f)
                quadTo(524f, 620f, 564.5f, 604f)
                quadTo(605f, 588f, 636f, 556f)
                lineTo(678f, 598f)
                quadTo(639f, 638f, 587.5f, 659f)
                quadTo(536f, 680f, 480f, 680f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(780f, 240f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(301f, 300f)
                lineTo(319f, 360f)
                lineTo(641f, 360f)
                lineTo(659f, 300f)
                lineTo(301f, 300f)
                close()
                moveTo(275f, 420f)
                lineTo(237f, 300f)
                lineTo(120f, 300f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 300f)
                lineTo(723f, 300f)
                lineTo(679f, 420f)
                lineTo(275f, 420f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Detector!!
    }

@Suppress("ObjectPropertyName")
private var _Detector: ImageVector? = null
