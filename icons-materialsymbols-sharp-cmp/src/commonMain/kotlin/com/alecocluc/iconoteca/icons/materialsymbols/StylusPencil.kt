package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.StylusPencil: ImageVector
    get() {
        if (_StylusPencil != null) {
            return _StylusPencil!!
        }
        _StylusPencil = ImageVector.Builder(
            name = "StylusPencil",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 634f)
                lineTo(446f, 120f)
                lineTo(514f, 120f)
                lineTo(715f, 634f)
                lineTo(245f, 634f)
                close()
                moveTo(332f, 574f)
                lineTo(628f, 574f)
                lineTo(480f, 200f)
                lineTo(332f, 574f)
                close()
                moveTo(332f, 574f)
                lineTo(628f, 574f)
                lineTo(332f, 574f)
                close()
                moveTo(160f, 840f)
                lineTo(199f, 734f)
                lineTo(761f, 734f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _StylusPencil!!
    }

@Suppress("ObjectPropertyName")
private var _StylusPencil: ImageVector? = null
