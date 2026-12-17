package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArrowBack2: ImageVector
    get() {
        if (_ArrowBack2 != null) {
            return _ArrowBack2!!
        }
        _ArrowBack2 = ImageVector.Builder(
            name = "ArrowBack2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 763f)
                lineTo(200f, 483f)
                lineTo(640f, 203f)
                lineTo(640f, 763f)
                close()
                moveTo(580f, 483f)
                close()
                moveTo(580f, 654f)
                lineTo(580f, 312f)
                lineTo(311f, 483f)
                lineTo(580f, 654f)
                close()
            }
        }.build()
        return _ArrowBack2!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBack2: ImageVector? = null
