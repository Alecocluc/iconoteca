package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DataThresholding: ImageVector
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
                moveTo(626f, 780f)
                lineTo(697f, 780f)
                lineTo(780f, 697f)
                lineTo(780f, 660f)
                lineTo(746f, 660f)
                lineTo(626f, 780f)
                close()
                moveTo(281f, 566f)
                lineTo(422f, 426f)
                lineTo(512f, 516f)
                lineTo(721f, 306f)
                lineTo(679f, 264f)
                lineTo(512f, 431f)
                lineTo(422f, 341f)
                lineTo(239f, 524f)
                lineTo(281f, 566f)
                close()
                moveTo(180f, 780f)
                lineTo(214f, 780f)
                lineTo(334f, 660f)
                lineTo(263f, 660f)
                lineTo(180f, 743f)
                lineTo(180f, 780f)
                close()
                moveTo(536f, 780f)
                lineTo(656f, 660f)
                lineTo(585f, 660f)
                lineTo(465f, 780f)
                lineTo(536f, 780f)
                close()
                moveTo(375f, 780f)
                lineTo(495f, 660f)
                lineTo(424f, 660f)
                lineTo(304f, 780f)
                lineTo(375f, 780f)
                close()
            }
        }.build()
        return _DataThresholding!!
    }

@Suppress("ObjectPropertyName")
private var _DataThresholding: ImageVector? = null
