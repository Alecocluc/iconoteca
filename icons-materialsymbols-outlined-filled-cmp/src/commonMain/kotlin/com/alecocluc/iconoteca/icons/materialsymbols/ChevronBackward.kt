package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChevronBackward: ImageVector
    get() {
        if (_ChevronBackward != null) {
            return _ChevronBackward!!
        }
        _ChevronBackward = ImageVector.Builder(
            name = "ChevronBackward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(561f, 720f)
                lineTo(320f, 479f)
                lineTo(561f, 238f)
                lineTo(604f, 281f)
                lineTo(406f, 479f)
                lineTo(604f, 677f)
                lineTo(561f, 720f)
                close()
            }
        }.build()
        return _ChevronBackward!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronBackward: ImageVector? = null
