package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NorthEast: ImageVector
    get() {
        if (_NorthEast != null) {
            return _NorthEast!!
        }
        _NorthEast = ImageVector.Builder(
            name = "NorthEast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 302f)
                lineTo(223f, 779f)
                quadTo(214f, 788f, 202f, 788f)
                quadTo(190f, 788f, 181f, 779f)
                quadTo(172f, 770f, 172f, 758f)
                quadTo(172f, 746f, 181f, 737f)
                lineTo(658f, 260f)
                lineTo(394f, 260f)
                quadTo(381f, 260f, 372.5f, 251.5f)
                quadTo(364f, 243f, 364f, 230f)
                quadTo(364f, 217f, 372.5f, 208.5f)
                quadTo(381f, 200f, 394f, 200f)
                lineTo(730f, 200f)
                quadTo(743f, 200f, 751.5f, 208.5f)
                quadTo(760f, 217f, 760f, 230f)
                lineTo(760f, 566f)
                quadTo(760f, 579f, 751.5f, 587.5f)
                quadTo(743f, 596f, 730f, 596f)
                quadTo(717f, 596f, 708.5f, 587.5f)
                quadTo(700f, 579f, 700f, 566f)
                lineTo(700f, 302f)
                close()
            }
        }.build()
        return _NorthEast!!
    }

@Suppress("ObjectPropertyName")
private var _NorthEast: ImageVector? = null
