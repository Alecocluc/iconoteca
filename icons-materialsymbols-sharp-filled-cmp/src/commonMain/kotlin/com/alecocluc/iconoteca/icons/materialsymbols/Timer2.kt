package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Timer2: ImageVector
    get() {
        if (_Timer2 != null) {
            return _Timer2!!
        }
        _Timer2 = ImageVector.Builder(
            name = "Timer2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 760f)
                lineTo(330f, 440f)
                lineTo(590f, 440f)
                lineTo(590f, 280f)
                lineTo(330f, 280f)
                lineTo(330f, 200f)
                lineTo(670f, 200f)
                lineTo(670f, 520f)
                lineTo(410f, 520f)
                lineTo(410f, 680f)
                lineTo(670f, 680f)
                lineTo(670f, 760f)
                lineTo(330f, 760f)
                close()
            }
        }.build()
        return _Timer2!!
    }

@Suppress("ObjectPropertyName")
private var _Timer2: ImageVector? = null
