package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirlineSeatIndividualSuite: ImageVector
    get() {
        if (_AirlineSeatIndividualSuite != null) {
            return _AirlineSeatIndividualSuite!!
        }
        _AirlineSeatIndividualSuite = ImageVector.Builder(
            name = "AirlineSeatIndividualSuite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 680f)
                lineTo(40f, 310f)
                lineTo(100f, 310f)
                lineTo(100f, 620f)
                lineTo(453f, 620f)
                lineTo(453f, 310f)
                lineTo(775f, 310f)
                quadTo(835f, 310f, 877.5f, 352.5f)
                quadTo(920f, 395f, 920f, 455f)
                lineTo(920f, 680f)
                lineTo(40f, 680f)
                close()
                moveTo(345.5f, 530.5f)
                quadTo(376f, 500f, 376f, 455f)
                quadTo(376f, 410f, 345.5f, 379.5f)
                quadTo(315f, 349f, 270f, 349f)
                quadTo(225f, 349f, 194.5f, 379.5f)
                quadTo(164f, 410f, 164f, 455f)
                quadTo(164f, 500f, 194.5f, 530.5f)
                quadTo(225f, 561f, 270f, 561f)
                quadTo(315f, 561f, 345.5f, 530.5f)
                close()
            }
        }.build()
        return _AirlineSeatIndividualSuite!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatIndividualSuite: ImageVector? = null
