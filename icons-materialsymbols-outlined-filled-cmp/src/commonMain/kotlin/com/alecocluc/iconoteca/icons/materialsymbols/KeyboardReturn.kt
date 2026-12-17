package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardReturn: ImageVector
    get() {
        if (_KeyboardReturn != null) {
            return _KeyboardReturn!!
        }
        _KeyboardReturn = ImageVector.Builder(
            name = "KeyboardReturn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(359f, 720f)
                lineTo(120f, 481f)
                lineTo(359f, 242f)
                lineTo(402f, 285f)
                lineTo(235f, 452f)
                lineTo(780f, 452f)
                lineTo(780f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 511f)
                lineTo(236f, 511f)
                lineTo(402f, 677f)
                lineTo(359f, 720f)
                close()
            }
        }.build()
        return _KeyboardReturn!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardReturn: ImageVector? = null
