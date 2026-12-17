package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.South: ImageVector
    get() {
        if (_South != null) {
            return _South!!
        }
        _South = ImageVector.Builder(
            name = "South",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(200f, 600f)
                lineTo(242f, 558f)
                lineTo(450f, 766f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 766f)
                lineTo(718f, 558f)
                lineTo(760f, 600f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _South!!
    }

@Suppress("ObjectPropertyName")
private var _South: ImageVector? = null
