package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowBackIos: ImageVector
    get() {
        if (_ArrowBackIos != null) {
            return _ArrowBackIos!!
        }
        _ArrowBackIos = ImageVector.Builder(
            name = "ArrowBackIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 880f)
                lineTo(0f, 480f)
                lineTo(400f, 80f)
                lineTo(456f, 137f)
                lineTo(113f, 480f)
                lineTo(456f, 823f)
                lineTo(400f, 880f)
                close()
            }
        }.build()
        return _ArrowBackIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBackIos: ImageVector? = null
