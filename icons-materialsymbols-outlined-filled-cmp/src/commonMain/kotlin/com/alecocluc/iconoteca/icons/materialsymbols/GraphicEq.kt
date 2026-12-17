package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GraphicEq: ImageVector
    get() {
        if (_GraphicEq != null) {
            return _GraphicEq!!
        }
        _GraphicEq = ImageVector.Builder(
            name = "GraphicEq",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 720f)
                lineTo(285f, 240f)
                lineTo(345f, 240f)
                lineTo(345f, 720f)
                lineTo(285f, 720f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(120f, 560f)
                lineTo(120f, 400f)
                lineTo(180f, 400f)
                lineTo(180f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(615f, 720f)
                lineTo(615f, 240f)
                lineTo(675f, 240f)
                lineTo(675f, 720f)
                lineTo(615f, 720f)
                close()
                moveTo(780f, 560f)
                lineTo(780f, 400f)
                lineTo(840f, 400f)
                lineTo(840f, 560f)
                lineTo(780f, 560f)
                close()
            }
        }.build()
        return _GraphicEq!!
    }

@Suppress("ObjectPropertyName")
private var _GraphicEq: ImageVector? = null
