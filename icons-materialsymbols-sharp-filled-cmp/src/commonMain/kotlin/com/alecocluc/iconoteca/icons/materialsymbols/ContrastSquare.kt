package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ContrastSquare: ImageVector
    get() {
        if (_ContrastSquare != null) {
            return _ContrastSquare!!
        }
        _ContrastSquare = ImageVector.Builder(
            name = "ContrastSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(224f, 350f)
                lineTo(300f, 350f)
                lineTo(300f, 426f)
                lineTo(350f, 426f)
                lineTo(350f, 350f)
                lineTo(426f, 350f)
                lineTo(426f, 300f)
                lineTo(350f, 300f)
                lineTo(350f, 224f)
                lineTo(300f, 224f)
                lineTo(300f, 300f)
                lineTo(224f, 300f)
                lineTo(224f, 350f)
                close()
                moveTo(720f, 650f)
                lineTo(494f, 650f)
                lineTo(494f, 600f)
                lineTo(720f, 600f)
                lineTo(720f, 650f)
                close()
            }
        }.build()
        return _ContrastSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ContrastSquare: ImageVector? = null
