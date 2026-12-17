package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardControlKey: ImageVector
    get() {
        if (_KeyboardControlKey != null) {
            return _KeyboardControlKey!!
        }
        _KeyboardControlKey = ImageVector.Builder(
            name = "KeyboardControlKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 522f)
                lineTo(200f, 480f)
                lineTo(480f, 200f)
                lineTo(760f, 480f)
                lineTo(718f, 522f)
                lineTo(480f, 285f)
                lineTo(242f, 522f)
                close()
            }
        }.build()
        return _KeyboardControlKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardControlKey: ImageVector? = null
