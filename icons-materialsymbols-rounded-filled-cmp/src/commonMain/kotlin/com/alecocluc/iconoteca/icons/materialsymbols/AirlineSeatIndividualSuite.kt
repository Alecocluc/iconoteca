package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineSeatIndividualSuite: ImageVector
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
                moveTo(100f, 680f)
                quadTo(75.25f, 680f, 57.63f, 662.37f)
                quadTo(40f, 644.75f, 40f, 620f)
                lineTo(40f, 340f)
                quadTo(40f, 327.25f, 48.68f, 318.62f)
                quadTo(57.35f, 310f, 70.18f, 310f)
                quadTo(83f, 310f, 91.5f, 318.62f)
                quadTo(100f, 327.25f, 100f, 340f)
                lineTo(100f, 620f)
                lineTo(453f, 620f)
                lineTo(453f, 370f)
                quadTo(453f, 345.25f, 470.63f, 327.62f)
                quadTo(488.25f, 310f, 513f, 310f)
                lineTo(775f, 310f)
                quadTo(834.81f, 310f, 877.41f, 352.59f)
                quadTo(920f, 395.19f, 920f, 455f)
                lineTo(920f, 620f)
                quadTo(920f, 644.75f, 902.38f, 662.37f)
                quadTo(884.75f, 680f, 860f, 680f)
                lineTo(100f, 680f)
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
