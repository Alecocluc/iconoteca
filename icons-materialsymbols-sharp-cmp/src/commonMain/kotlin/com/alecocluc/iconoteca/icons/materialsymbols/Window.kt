package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Window: ImageVector
    get() {
        if (_Window != null) {
            return _Window!!
        }
        _Window = ImageVector.Builder(
            name = "Window",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                close()
                moveTo(510f, 510f)
                lineTo(510f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 510f)
                lineTo(510f, 510f)
                close()
                moveTo(510f, 450f)
                lineTo(780f, 450f)
                lineTo(780f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 450f)
                close()
                moveTo(450f, 450f)
                lineTo(450f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 450f)
                lineTo(450f, 450f)
                close()
                moveTo(450f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 510f)
                close()
            }
        }.build()
        return _Window!!
    }

@Suppress("ObjectPropertyName")
private var _Window: ImageVector? = null
