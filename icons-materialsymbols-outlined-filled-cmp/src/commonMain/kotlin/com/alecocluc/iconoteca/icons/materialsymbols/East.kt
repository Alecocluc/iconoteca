package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.East: ImageVector
    get() {
        if (_East != null) {
            return _East!!
        }
        _East = ImageVector.Builder(
            name = "East",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 760f)
                lineTo(558f, 718f)
                lineTo(766f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(766f, 450f)
                lineTo(558f, 242f)
                lineTo(600f, 200f)
                lineTo(880f, 480f)
                lineTo(600f, 760f)
                close()
            }
        }.build()
        return _East!!
    }

@Suppress("ObjectPropertyName")
private var _East: ImageVector? = null
