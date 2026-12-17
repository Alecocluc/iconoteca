package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TravelLuggageAndBags: ImageVector
    get() {
        if (_TravelLuggageAndBags != null) {
            return _TravelLuggageAndBags!!
        }
        _TravelLuggageAndBags = ImageVector.Builder(
            name = "TravelLuggageAndBags",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(425f, 240f)
                lineTo(535f, 240f)
                lineTo(535f, 140f)
                lineTo(425f, 140f)
                lineTo(425f, 240f)
                close()
                moveTo(333.5f, 453.5f)
                quadTo(263f, 428f, 200f, 385f)
                lineTo(200f, 240f)
                lineTo(365f, 240f)
                lineTo(365f, 80f)
                lineTo(595f, 80f)
                lineTo(595f, 240f)
                lineTo(760f, 240f)
                lineTo(760f, 385f)
                quadTo(697f, 428f, 626.5f, 453.5f)
                quadTo(556f, 479f, 480f, 479f)
                quadTo(404f, 479f, 333.5f, 453.5f)
                close()
                moveTo(260f, 880f)
                lineTo(260f, 835f)
                lineTo(200f, 835f)
                lineTo(200f, 445f)
                quadTo(254f, 487f, 317.5f, 511f)
                quadTo(381f, 535f, 450f, 539f)
                lineTo(450f, 580f)
                lineTo(510f, 580f)
                lineTo(510f, 539f)
                quadTo(579f, 535f, 642.5f, 511f)
                quadTo(706f, 487f, 760f, 445f)
                lineTo(760f, 835f)
                lineTo(700f, 835f)
                lineTo(700f, 880f)
                lineTo(640f, 880f)
                lineTo(640f, 835f)
                lineTo(320f, 835f)
                lineTo(320f, 880f)
                lineTo(260f, 880f)
                close()
            }
        }.build()
        return _TravelLuggageAndBags!!
    }

@Suppress("ObjectPropertyName")
private var _TravelLuggageAndBags: ImageVector? = null
