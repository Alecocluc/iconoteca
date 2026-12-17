package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineEndArrow: ImageVector
    get() {
        if (_LineEndArrow != null) {
            return _LineEndArrow!!
        }
        _LineEndArrow = ImageVector.Builder(
            name = "LineEndArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(486f, 731f)
                quadTo(471f, 741f, 455.5f, 732.19f)
                quadTo(440f, 723.38f, 440f, 705f)
                lineTo(440f, 510f)
                lineTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 255f)
                quadTo(440f, 236.62f, 455.5f, 227.81f)
                quadTo(471f, 219f, 486f, 229f)
                lineTo(840f, 455f)
                quadTo(854f, 463.79f, 854f, 479.89f)
                quadTo(854f, 496f, 840f, 505f)
                lineTo(486f, 731f)
                close()
            }
        }.build()
        return _LineEndArrow!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndArrow: ImageVector? = null
