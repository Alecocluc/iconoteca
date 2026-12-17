package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwitchRight: ImageVector
    get() {
        if (_SwitchRight != null) {
            return _SwitchRight!!
        }
        _SwitchRight = ImageVector.Builder(
            name = "SwitchRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(590f, 718f)
                quadTo(579f, 718f, 569.5f, 710f)
                quadTo(560f, 702f, 560f, 688f)
                lineTo(560f, 272f)
                quadTo(560f, 258f, 569.5f, 250f)
                quadTo(579f, 242f, 590f, 242f)
                quadTo(595f, 242f, 600.5f, 244f)
                quadTo(606f, 246f, 611f, 251f)
                lineTo(819f, 459f)
                quadTo(824f, 464f, 826f, 469f)
                quadTo(828f, 474f, 828f, 480f)
                quadTo(828f, 486f, 826f, 491f)
                quadTo(824f, 496f, 819f, 501f)
                lineTo(611f, 709f)
                quadTo(606f, 714f, 600.5f, 716f)
                quadTo(595f, 718f, 590f, 718f)
                close()
                moveTo(615f, 627f)
                lineTo(762f, 480f)
                lineTo(615f, 333f)
                lineTo(615f, 627f)
                close()
                moveTo(370f, 718f)
                quadTo(365f, 718f, 359.5f, 716f)
                quadTo(354f, 714f, 349f, 709f)
                lineTo(141f, 501f)
                quadTo(136f, 496f, 134f, 491f)
                quadTo(132f, 486f, 132f, 480f)
                quadTo(132f, 474f, 134f, 469f)
                quadTo(136f, 464f, 141f, 459f)
                lineTo(349f, 251f)
                quadTo(354f, 246f, 359.5f, 244f)
                quadTo(365f, 242f, 370f, 242f)
                quadTo(381f, 242f, 390.5f, 250f)
                quadTo(400f, 258f, 400f, 272f)
                lineTo(400f, 688f)
                quadTo(400f, 702f, 390.5f, 710f)
                quadTo(381f, 718f, 370f, 718f)
                close()
            }
        }.build()
        return _SwitchRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchRight: ImageVector? = null
