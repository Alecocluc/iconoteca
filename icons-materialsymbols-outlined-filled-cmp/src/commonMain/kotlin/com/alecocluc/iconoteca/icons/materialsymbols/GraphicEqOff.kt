package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GraphicEqOff: ImageVector
    get() {
        if (_GraphicEqOff != null) {
            return _GraphicEqOff!!
        }
        _GraphicEqOff = ImageVector.Builder(
            name = "GraphicEqOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(510f, 596f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                lineTo(450f, 536f)
                lineTo(345f, 431f)
                lineTo(345f, 720f)
                lineTo(285f, 720f)
                lineTo(285f, 371f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(120f, 560f)
                lineTo(120f, 400f)
                lineTo(180f, 400f)
                lineTo(180f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(510f, 424f)
                lineTo(450f, 364f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 424f)
                close()
                moveTo(675f, 589f)
                lineTo(615f, 529f)
                lineTo(615f, 240f)
                lineTo(675f, 240f)
                lineTo(675f, 589f)
                close()
                moveTo(780f, 560f)
                lineTo(780f, 400f)
                lineTo(840f, 400f)
                lineTo(840f, 560f)
                lineTo(780f, 560f)
                close()
            }
        }.build()
        return _GraphicEqOff!!
    }

@Suppress("ObjectPropertyName")
private var _GraphicEqOff: ImageVector? = null
