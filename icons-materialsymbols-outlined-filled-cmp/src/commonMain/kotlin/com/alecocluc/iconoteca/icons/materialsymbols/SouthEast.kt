package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SouthEast: ImageVector
    get() {
        if (_SouthEast != null) {
            return _SouthEast!!
        }
        _SouthEast = ImageVector.Builder(
            name = "SouthEast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(364f, 760f)
                lineTo(364f, 700f)
                lineTo(658f, 700f)
                lineTo(160f, 202f)
                lineTo(202f, 160f)
                lineTo(700f, 658f)
                lineTo(700f, 364f)
                lineTo(760f, 364f)
                lineTo(760f, 760f)
                lineTo(364f, 760f)
                close()
            }
        }.build()
        return _SouthEast!!
    }

@Suppress("ObjectPropertyName")
private var _SouthEast: ImageVector? = null
