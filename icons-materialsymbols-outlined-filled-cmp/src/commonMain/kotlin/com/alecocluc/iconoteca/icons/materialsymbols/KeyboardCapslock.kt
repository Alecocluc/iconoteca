package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardCapslock: ImageVector
    get() {
        if (_KeyboardCapslock != null) {
            return _KeyboardCapslock!!
        }
        _KeyboardCapslock = ImageVector.Builder(
            name = "KeyboardCapslock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(240f, 660f)
                lineTo(720f, 660f)
                lineTo(720f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(480f, 224f)
                lineTo(715f, 459f)
                lineTo(672f, 502f)
                lineTo(480f, 310f)
                lineTo(292f, 498f)
                lineTo(249f, 455f)
                lineTo(480f, 224f)
                close()
            }
        }.build()
        return _KeyboardCapslock!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardCapslock: ImageVector? = null
