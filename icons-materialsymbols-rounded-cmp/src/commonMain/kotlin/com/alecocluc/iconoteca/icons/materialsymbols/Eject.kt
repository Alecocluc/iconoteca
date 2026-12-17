package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 700f)
                lineTo(730f, 700f)
                quadTo(743f, 700f, 751.5f, 708.5f)
                quadTo(760f, 717f, 760f, 730f)
                quadTo(760f, 743f, 751.5f, 751.5f)
                quadTo(743f, 760f, 730f, 760f)
                lineTo(230f, 760f)
                quadTo(217f, 760f, 208.5f, 751.5f)
                quadTo(200f, 743f, 200f, 730f)
                quadTo(200f, 717f, 208.5f, 708.5f)
                quadTo(217f, 700f, 230f, 700f)
                close()
                moveTo(240f, 561f)
                lineTo(455f, 238f)
                quadTo(460f, 231f, 466f, 227.5f)
                quadTo(472f, 224f, 480f, 224f)
                quadTo(488f, 224f, 494f, 227.5f)
                quadTo(500f, 231f, 505f, 238f)
                lineTo(720f, 561f)
                quadTo(730f, 576f, 721.5f, 592f)
                quadTo(713f, 608f, 695f, 608f)
                lineTo(265f, 608f)
                quadTo(247f, 608f, 238.5f, 592f)
                quadTo(230f, 576f, 240f, 561f)
                close()
                moveTo(481f, 548f)
                close()
                moveTo(319f, 548f)
                lineTo(641f, 548f)
                lineTo(480f, 310f)
                lineTo(319f, 548f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
