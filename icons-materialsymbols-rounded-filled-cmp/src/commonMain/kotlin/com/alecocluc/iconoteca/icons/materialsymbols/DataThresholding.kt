package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DataThresholding: ImageVector
    get() {
        if (_DataThresholding != null) {
            return _DataThresholding!!
        }
        _DataThresholding = ImageVector.Builder(
            name = "DataThresholding",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 805f, 822.5f, 822.5f)
                quadTo(805f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(422f, 426f)
                lineTo(491f, 495f)
                quadTo(500f, 504f, 512f, 504f)
                quadTo(524f, 504f, 533f, 495f)
                lineTo(700f, 327f)
                quadTo(709f, 318f, 709f, 306f)
                quadTo(709f, 294f, 700f, 285f)
                quadTo(691f, 276f, 679f, 276f)
                quadTo(667f, 276f, 658f, 285f)
                lineTo(512f, 431f)
                lineTo(443f, 362f)
                quadTo(434f, 353f, 422f, 353f)
                quadTo(410f, 353f, 401f, 362f)
                lineTo(260f, 503f)
                quadTo(251f, 512f, 251f, 524f)
                quadTo(251f, 536f, 260f, 545f)
                quadTo(269f, 554f, 281f, 553.5f)
                quadTo(293f, 553f, 302f, 545f)
                lineTo(422f, 426f)
                close()
                moveTo(263f, 660f)
                lineTo(180f, 743f)
                lineTo(180f, 780f)
                lineTo(214f, 780f)
                lineTo(334f, 660f)
                lineTo(263f, 660f)
                close()
                moveTo(424f, 660f)
                lineTo(304f, 780f)
                lineTo(375f, 780f)
                lineTo(495f, 660f)
                lineTo(424f, 660f)
                close()
                moveTo(585f, 660f)
                lineTo(465f, 780f)
                lineTo(536f, 780f)
                lineTo(656f, 660f)
                lineTo(585f, 660f)
                close()
                moveTo(746f, 660f)
                lineTo(626f, 780f)
                lineTo(697f, 780f)
                lineTo(780f, 697f)
                lineTo(780f, 660f)
                lineTo(746f, 660f)
                close()
            }
        }.build()
        return _DataThresholding!!
    }

@Suppress("ObjectPropertyName")
private var _DataThresholding: ImageVector? = null
