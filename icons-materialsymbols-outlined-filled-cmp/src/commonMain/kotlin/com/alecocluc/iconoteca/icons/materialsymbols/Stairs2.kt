package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stairs2: ImageVector
    get() {
        if (_Stairs2 != null) {
            return _Stairs2!!
        }
        _Stairs2 = ImageVector.Builder(
            name = "Stairs2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 700f)
                lineTo(326.5f, 700f)
                lineTo(326.5f, 450f)
                lineTo(573f, 450f)
                lineTo(573f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 260f)
                lineTo(633.5f, 260f)
                lineTo(633.5f, 510f)
                lineTo(387f, 510f)
                lineTo(387f, 760f)
                lineTo(80f, 760f)
                close()
            }
        }.build()
        return _Stairs2!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs2: ImageVector? = null
