package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Exclamation: ImageVector
    get() {
        if (_Exclamation != null) {
            return _Exclamation!!
        }
        _Exclamation = ImageVector.Builder(
            name = "Exclamation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 580f)
                lineTo(450f, 200f)
                lineTo(510f, 200f)
                lineTo(510f, 580f)
                lineTo(450f, 580f)
                close()
                moveTo(450f, 760f)
                lineTo(450f, 700f)
                lineTo(510f, 700f)
                lineTo(510f, 760f)
                lineTo(450f, 760f)
                close()
            }
        }.build()
        return _Exclamation!!
    }

@Suppress("ObjectPropertyName")
private var _Exclamation: ImageVector? = null
