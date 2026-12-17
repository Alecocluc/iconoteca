package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Steps: ImageVector
    get() {
        if (_Steps != null) {
            return _Steps!!
        }
        _Steps = ImageVector.Builder(
            name = "Steps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(805f, 880f)
                lineTo(293f, 390f)
                lineTo(68f, 390f)
                lineTo(308f, 69f)
                lineTo(440f, 135f)
                lineTo(440f, 267f)
                lineTo(587f, 231f)
                lineTo(675f, 498f)
                lineTo(880f, 703f)
                lineTo(850f, 880f)
                lineTo(805f, 880f)
                close()
                moveTo(505f, 880f)
                lineTo(32f, 450f)
                lineTo(268f, 450f)
                lineTo(717f, 880f)
                lineTo(505f, 880f)
                close()
            }
        }.build()
        return _Steps!!
    }

@Suppress("ObjectPropertyName")
private var _Steps: ImageVector? = null
