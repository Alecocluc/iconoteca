package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwitchLeft: ImageVector
    get() {
        if (_SwitchLeft != null) {
            return _SwitchLeft!!
        }
        _SwitchLeft = ImageVector.Builder(
            name = "SwitchLeft",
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
                moveTo(345f, 627f)
                lineTo(345f, 333f)
                lineTo(198f, 480f)
                lineTo(345f, 627f)
                close()
                moveTo(560f, 760f)
                lineTo(560f, 200f)
                lineTo(840f, 480f)
                lineTo(560f, 760f)
                close()
            }
        }.build()
        return _SwitchLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchLeft: ImageVector? = null
