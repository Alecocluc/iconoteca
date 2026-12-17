package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SouthEast: ImageVector
    get() {
        if (_SouthEast != null) {
            return _SouthEast!!
        }
        _SouthEast = ImageVector.Builder(
            name = "SouthEast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(658f, 700f)
                lineTo(181f, 223f)
                quadTo(172f, 214f, 172f, 202f)
                quadTo(172f, 190f, 181f, 181f)
                quadTo(190f, 172f, 202f, 172f)
                quadTo(214f, 172f, 223f, 181f)
                lineTo(700f, 658f)
                lineTo(700f, 394f)
                quadTo(700f, 381f, 708.5f, 372.5f)
                quadTo(717f, 364f, 730f, 364f)
                quadTo(743f, 364f, 751.5f, 372.5f)
                quadTo(760f, 381f, 760f, 394f)
                lineTo(760f, 730f)
                quadTo(760f, 743f, 751.5f, 751.5f)
                quadTo(743f, 760f, 730f, 760f)
                lineTo(394f, 760f)
                quadTo(381f, 760f, 372.5f, 751.5f)
                quadTo(364f, 743f, 364f, 730f)
                quadTo(364f, 717f, 372.5f, 708.5f)
                quadTo(381f, 700f, 394f, 700f)
                lineTo(658f, 700f)
                close()
            }
        }.build()
        return _SouthEast!!
    }

@Suppress("ObjectPropertyName")
private var _SouthEast: ImageVector? = null
