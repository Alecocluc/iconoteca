package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardOptionKey: ImageVector
    get() {
        if (_KeyboardOptionKey != null) {
            return _KeyboardOptionKey!!
        }
        _KeyboardOptionKey = ImageVector.Builder(
            name = "KeyboardOptionKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(597f, 760f)
                lineTo(320f, 260f)
                lineTo(120f, 260f)
                lineTo(120f, 200f)
                lineTo(354f, 200f)
                lineTo(631f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 760f)
                lineTo(597f, 760f)
                close()
                moveTo(610f, 260f)
                lineTo(610f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 260f)
                lineTo(610f, 260f)
                close()
            }
        }.build()
        return _KeyboardOptionKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOptionKey: ImageVector? = null
