package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowLeftAlt: ImageVector
    get() {
        if (_ArrowLeftAlt != null) {
            return _ArrowLeftAlt!!
        }
        _ArrowLeftAlt = ImageVector.Builder(
            name = "ArrowLeftAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 720f)
                lineTo(160f, 480f)
                lineTo(401f, 239f)
                lineTo(444f, 281f)
                lineTo(275f, 450f)
                lineTo(801f, 450f)
                lineTo(801f, 510f)
                lineTo(275f, 510f)
                lineTo(443f, 678f)
                lineTo(400f, 720f)
                close()
            }
        }.build()
        return _ArrowLeftAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeftAlt: ImageVector? = null
