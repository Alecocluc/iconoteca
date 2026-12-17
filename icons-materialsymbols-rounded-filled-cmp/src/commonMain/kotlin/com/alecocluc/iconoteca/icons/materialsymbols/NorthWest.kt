package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NorthWest: ImageVector
    get() {
        if (_NorthWest != null) {
            return _NorthWest!!
        }
        _NorthWest = ImageVector.Builder(
            name = "NorthWest",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 302f)
                lineTo(260f, 566f)
                quadTo(260f, 579f, 251.5f, 587.5f)
                quadTo(243f, 596f, 230f, 596f)
                quadTo(217f, 596f, 208.5f, 587.5f)
                quadTo(200f, 579f, 200f, 566f)
                lineTo(200f, 230f)
                quadTo(200f, 217f, 208.5f, 208.5f)
                quadTo(217f, 200f, 230f, 200f)
                lineTo(566f, 200f)
                quadTo(579f, 200f, 587.5f, 208.5f)
                quadTo(596f, 217f, 596f, 230f)
                quadTo(596f, 243f, 587.5f, 251.5f)
                quadTo(579f, 260f, 566f, 260f)
                lineTo(302f, 260f)
                lineTo(779f, 737f)
                quadTo(788f, 746f, 788f, 758f)
                quadTo(788f, 770f, 779f, 779f)
                quadTo(770f, 788f, 758f, 788f)
                quadTo(746f, 788f, 737f, 779f)
                lineTo(260f, 302f)
                close()
            }
        }.build()
        return _NorthWest!!
    }

@Suppress("ObjectPropertyName")
private var _NorthWest: ImageVector? = null
