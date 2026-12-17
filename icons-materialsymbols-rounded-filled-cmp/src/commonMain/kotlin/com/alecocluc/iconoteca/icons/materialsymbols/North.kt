package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.North: ImageVector
    get() {
        if (_North != null) {
            return _North!!
        }
        _North = ImageVector.Builder(
            name = "North",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 871.5f)
                quadTo(450f, 863f, 450f, 850f)
                lineTo(450f, 194f)
                lineTo(263f, 381f)
                quadTo(254f, 390f, 242f, 390f)
                quadTo(230f, 390f, 221f, 381f)
                quadTo(212f, 372f, 212f, 360f)
                quadTo(212f, 348f, 221f, 339f)
                lineTo(459f, 101f)
                quadTo(464f, 96f, 469f, 94f)
                quadTo(474f, 92f, 480f, 92f)
                quadTo(486f, 92f, 491f, 94f)
                quadTo(496f, 96f, 501f, 101f)
                lineTo(739f, 339f)
                quadTo(748f, 348f, 748f, 360f)
                quadTo(748f, 372f, 739f, 381f)
                quadTo(730f, 390f, 718f, 390f)
                quadTo(706f, 390f, 697f, 381f)
                lineTo(510f, 194f)
                lineTo(510f, 850f)
                quadTo(510f, 863f, 501.5f, 871.5f)
                quadTo(493f, 880f, 480f, 880f)
                quadTo(467f, 880f, 458.5f, 871.5f)
                close()
            }
        }.build()
        return _North!!
    }

@Suppress("ObjectPropertyName")
private var _North: ImageVector? = null
