package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CallReceived: ImageVector
    get() {
        if (_CallReceived != null) {
            return _CallReceived!!
        }
        _CallReceived = ImageVector.Builder(
            name = "CallReceived",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 760f)
                quadTo(217f, 760f, 208.5f, 751.5f)
                quadTo(200f, 743f, 200f, 730f)
                lineTo(200f, 394f)
                quadTo(200f, 381f, 208.5f, 372.5f)
                quadTo(217f, 364f, 230f, 364f)
                quadTo(243f, 364f, 251.5f, 372.5f)
                quadTo(260f, 381f, 260f, 394f)
                lineTo(260f, 658f)
                lineTo(737f, 181f)
                quadTo(746f, 172f, 758f, 172f)
                quadTo(770f, 172f, 779f, 181f)
                quadTo(788f, 190f, 788f, 202f)
                quadTo(788f, 214f, 779f, 223f)
                lineTo(302f, 700f)
                lineTo(566f, 700f)
                quadTo(579f, 700f, 587.5f, 708.5f)
                quadTo(596f, 717f, 596f, 730f)
                quadTo(596f, 743f, 587.5f, 751.5f)
                quadTo(579f, 760f, 566f, 760f)
                lineTo(230f, 760f)
                close()
            }
        }.build()
        return _CallReceived!!
    }

@Suppress("ObjectPropertyName")
private var _CallReceived: ImageVector? = null
