package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardDoubleArrowUp: ImageVector
    get() {
        if (_KeyboardDoubleArrowUp != null) {
            return _KeyboardDoubleArrowUp!!
        }
        _KeyboardDoubleArrowUp = ImageVector.Builder(
            name = "KeyboardDoubleArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 735f)
                lineTo(240f, 693f)
                lineTo(480f, 453f)
                lineTo(720f, 693f)
                lineTo(678f, 735f)
                lineTo(480f, 537f)
                lineTo(282f, 735f)
                close()
                moveTo(282f, 482f)
                lineTo(240f, 440f)
                lineTo(480f, 200f)
                lineTo(720f, 440f)
                lineTo(678f, 482f)
                lineTo(480f, 284f)
                lineTo(282f, 482f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowUp: ImageVector? = null
