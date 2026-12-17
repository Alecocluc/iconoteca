package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineEndArrowNotch: ImageVector
    get() {
        if (_LineEndArrowNotch != null) {
            return _LineEndArrowNotch!!
        }
        _LineEndArrowNotch = ImageVector.Builder(
            name = "LineEndArrowNotch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 760f)
                lineTo(593f, 510f)
                lineTo(90f, 510f)
                lineTo(90f, 450f)
                lineTo(593f, 450f)
                lineTo(440f, 200f)
                lineTo(880f, 480f)
                lineTo(440f, 760f)
                close()
            }
        }.build()
        return _LineEndArrowNotch!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndArrowNotch: ImageVector? = null
