package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PowerInput: ImageVector
    get() {
        if (_PowerInput != null) {
            return _PowerInput!!
        }
        _PowerInput = ImageVector.Builder(
            name = "PowerInput",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 570f)
                lineTo(80f, 510f)
                lineTo(294f, 510f)
                lineTo(294f, 570f)
                lineTo(80f, 570f)
                close()
                moveTo(80f, 450f)
                lineTo(80f, 390f)
                lineTo(840f, 390f)
                lineTo(840f, 450f)
                lineTo(80f, 450f)
                close()
                moveTo(354f, 570f)
                lineTo(354f, 510f)
                lineTo(567f, 510f)
                lineTo(567f, 570f)
                lineTo(354f, 570f)
                close()
                moveTo(627f, 570f)
                lineTo(627f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 570f)
                lineTo(627f, 570f)
                close()
            }
        }.build()
        return _PowerInput!!
    }

@Suppress("ObjectPropertyName")
private var _PowerInput: ImageVector? = null
