package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.StickyNote: ImageVector
    get() {
        if (_StickyNote != null) {
            return _StickyNote!!
        }
        _StickyNote = ImageVector.Builder(
            name = "StickyNote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(639f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 639f)
                lineTo(639f, 840f)
                close()
                moveTo(609f, 780f)
                lineTo(609f, 608.57f)
                lineTo(780f, 608.57f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(609f, 780f)
                close()
                moveTo(450f, 639f)
                lineTo(510f, 639f)
                lineTo(510f, 381f)
                lineTo(639f, 381f)
                lineTo(639f, 321f)
                lineTo(321f, 321f)
                lineTo(321f, 381f)
                lineTo(450f, 381f)
                lineTo(450f, 639f)
                close()
                moveTo(609f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _StickyNote!!
    }

@Suppress("ObjectPropertyName")
private var _StickyNote: ImageVector? = null
