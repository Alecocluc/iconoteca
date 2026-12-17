package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.UnknownMed: ImageVector
    get() {
        if (_UnknownMed != null) {
            return _UnknownMed!!
        }
        _UnknownMed = ImageVector.Builder(
            name = "UnknownMed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 510f)
                lineTo(80f, 410f)
                lineTo(440f, 410f)
                lineTo(440f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(520f, 510f)
                lineTo(520f, 410f)
                lineTo(880f, 410f)
                lineTo(880f, 510f)
                lineTo(520f, 510f)
                close()
            }
        }.build()
        return _UnknownMed!!
    }

@Suppress("ObjectPropertyName")
private var _UnknownMed: ImageVector? = null
