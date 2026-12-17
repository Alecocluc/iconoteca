package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Add: ImageVector
    get() {
        if (_Add != null) {
            return _Add!!
        }
        _Add = ImageVector.Builder(
            name = "Add",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 510f)
                lineTo(200f, 510f)
                lineTo(200f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 200f)
                lineTo(510f, 200f)
                lineTo(510f, 450f)
                lineTo(760f, 450f)
                lineTo(760f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 760f)
                lineTo(450f, 760f)
                lineTo(450f, 510f)
                close()
            }
        }.build()
        return _Add!!
    }

@Suppress("ObjectPropertyName")
private var _Add: ImageVector? = null
