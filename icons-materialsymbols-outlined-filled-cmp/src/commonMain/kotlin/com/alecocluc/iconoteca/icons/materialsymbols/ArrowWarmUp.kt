package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowWarmUp: ImageVector
    get() {
        if (_ArrowWarmUp != null) {
            return _ArrowWarmUp!!
        }
        _ArrowWarmUp = ImageVector.Builder(
            name = "ArrowWarmUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 194f)
                lineTo(242f, 402f)
                lineTo(200f, 360f)
                lineTo(480f, 80f)
                lineTo(760f, 360f)
                lineTo(718f, 402f)
                lineTo(510f, 194f)
                lineTo(510f, 500f)
                lineTo(450f, 500f)
                lineTo(450f, 194f)
                close()
                moveTo(450f, 700f)
                lineTo(450f, 560f)
                lineTo(510f, 560f)
                lineTo(510f, 700f)
                lineTo(450f, 700f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 760f)
                lineTo(510f, 760f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
            }
        }.build()
        return _ArrowWarmUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWarmUp: ImageVector? = null
