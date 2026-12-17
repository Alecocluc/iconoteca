package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineStartSquare: ImageVector
    get() {
        if (_LineStartSquare != null) {
            return _LineStartSquare!!
        }
        _LineStartSquare = ImageVector.Builder(
            name = "LineStartSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 700f)
                lineTo(80f, 700f)
                lineTo(80f, 260f)
                lineTo(520f, 260f)
                lineTo(520f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 700f)
                close()
            }
        }.build()
        return _LineStartSquare!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartSquare: ImageVector? = null
