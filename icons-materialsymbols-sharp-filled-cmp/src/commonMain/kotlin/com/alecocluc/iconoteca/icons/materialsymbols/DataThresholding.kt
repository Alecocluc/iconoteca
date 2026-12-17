package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DataThresholding: ImageVector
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
                moveTo(679f, 264f)
                lineTo(512f, 431f)
                lineTo(422f, 341f)
                lineTo(239f, 524f)
                lineTo(281f, 566f)
                lineTo(422f, 426f)
                lineTo(512f, 516f)
                lineTo(721f, 306f)
                lineTo(679f, 264f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _DataThresholding!!
    }

@Suppress("ObjectPropertyName")
private var _DataThresholding: ImageVector? = null
