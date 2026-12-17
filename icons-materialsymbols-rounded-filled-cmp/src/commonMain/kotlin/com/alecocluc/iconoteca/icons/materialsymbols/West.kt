package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.West: ImageVector
    get() {
        if (_West != null) {
            return _West!!
        }
        _West = ImageVector.Builder(
            name = "West",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(194f, 510f)
                lineTo(850f, 510f)
                quadTo(863f, 510f, 871.5f, 501.5f)
                quadTo(880f, 493f, 880f, 480f)
                quadTo(880f, 467f, 871.5f, 458.5f)
                quadTo(863f, 450f, 850f, 450f)
                lineTo(194f, 450f)
                lineTo(381f, 263f)
                quadTo(390f, 254f, 390f, 242f)
                quadTo(390f, 230f, 381f, 221f)
                quadTo(372f, 212f, 360f, 212f)
                quadTo(348f, 212f, 339f, 221f)
                lineTo(101f, 459f)
                quadTo(96f, 464f, 94f, 469f)
                quadTo(92f, 474f, 92f, 480f)
                quadTo(92f, 486f, 94f, 491f)
                quadTo(96f, 496f, 101f, 501f)
                lineTo(339f, 739f)
                quadTo(348f, 748f, 360f, 748f)
                quadTo(372f, 748f, 381f, 739f)
                quadTo(390f, 730f, 390f, 718f)
                quadTo(390f, 706f, 381f, 697f)
                lineTo(194f, 510f)
                close()
            }
        }.build()
        return _West!!
    }

@Suppress("ObjectPropertyName")
private var _West: ImageVector? = null
