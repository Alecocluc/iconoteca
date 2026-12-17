package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AirlineSeatLegroomExtra: ImageVector
    get() {
        if (_AirlineSeatLegroomExtra != null) {
            return _AirlineSeatLegroomExtra!!
        }
        _AirlineSeatLegroomExtra = ImageVector.Builder(
            name = "AirlineSeatLegroomExtra",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 120f)
                lineTo(140f, 120f)
                lineTo(140f, 620f)
                lineTo(520f, 620f)
                lineTo(520f, 680f)
                close()
                moveTo(747f, 840f)
                lineTo(606f, 550f)
                lineTo(230f, 550f)
                lineTo(230f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 370f)
                lineTo(624f, 370f)
                lineTo(789f, 710f)
                lineTo(894f, 663f)
                lineTo(942f, 752f)
                lineTo(747f, 840f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomExtra: ImageVector? = null
