package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LineEndArrow: ImageVector
    get() {
        if (_LineEndArrow != null) {
            return _LineEndArrow!!
        }
        _LineEndArrow = ImageVector.Builder(
            name = "LineEndArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 760f)
                lineTo(440f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 200f)
                lineTo(880f, 480f)
                lineTo(440f, 760f)
                close()
                moveTo(500f, 651f)
                lineTo(768f, 480f)
                lineTo(500f, 309f)
                lineTo(500f, 651f)
                close()
                moveTo(500f, 480f)
                close()
            }
        }.build()
        return _LineEndArrow!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndArrow: ImageVector? = null
