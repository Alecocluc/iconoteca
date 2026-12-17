package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Add2: ImageVector
    get() {
        if (_Add2 != null) {
            return _Add2!!
        }
        _Add2 = ImageVector.Builder(
            name = "Add2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _Add2!!
    }

@Suppress("ObjectPropertyName")
private var _Add2: ImageVector? = null
