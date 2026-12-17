package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Timer1: ImageVector
    get() {
        if (_Timer1 != null) {
            return _Timer1!!
        }
        _Timer1 = ImageVector.Builder(
            name = "Timer1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 760f)
                lineTo(520f, 280f)
                lineTo(320f, 280f)
                lineTo(320f, 200f)
                lineTo(600f, 200f)
                lineTo(600f, 760f)
                lineTo(520f, 760f)
                close()
            }
        }.build()
        return _Timer1!!
    }

@Suppress("ObjectPropertyName")
private var _Timer1: ImageVector? = null
