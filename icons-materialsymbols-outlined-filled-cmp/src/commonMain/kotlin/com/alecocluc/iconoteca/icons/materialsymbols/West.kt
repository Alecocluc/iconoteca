package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.West: ImageVector
    get() {
        if (_West != null) {
            return _West!!
        }
        _West = ImageVector.Builder(
            name = "West",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 760f)
                lineTo(80f, 480f)
                lineTo(360f, 200f)
                lineTo(402f, 242f)
                lineTo(194f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(194f, 510f)
                lineTo(402f, 718f)
                lineTo(360f, 760f)
                close()
            }
        }.build()
        return _West!!
    }

@Suppress("ObjectPropertyName")
private var _West: ImageVector? = null
