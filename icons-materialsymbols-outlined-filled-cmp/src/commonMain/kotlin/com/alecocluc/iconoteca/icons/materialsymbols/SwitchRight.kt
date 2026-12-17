package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwitchRight: ImageVector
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
                moveTo(400f, 760f)
                lineTo(120f, 480f)
                lineTo(400f, 200f)
                lineTo(400f, 760f)
                close()
                moveTo(560f, 760f)
                lineTo(560f, 200f)
                lineTo(840f, 480f)
                lineTo(560f, 760f)
                close()
                moveTo(615f, 627f)
                lineTo(762f, 480f)
                lineTo(615f, 333f)
                lineTo(615f, 627f)
                close()
            }
        }.build()
        return _SwitchRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchRight: ImageVector? = null
