package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowBackIosNew: ImageVector
    get() {
        if (_ArrowBackIosNew != null) {
            return _ArrowBackIosNew!!
        }
        _ArrowBackIosNew = ImageVector.Builder(
            name = "ArrowBackIosNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(655f, 880f)
                lineTo(255f, 480f)
                lineTo(655f, 80f)
                lineTo(711f, 137f)
                lineTo(368f, 480f)
                lineTo(711f, 823f)
                lineTo(655f, 880f)
                close()
            }
        }.build()
        return _ArrowBackIosNew!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIosNew: ImageVector? = null
