package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StylusPencil: ImageVector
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
                moveTo(160f, 840f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 208f, 747.5f)
                quadTo(227f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733f, 734f, 752f, 747.5f)
                quadTo(771f, 761f, 779f, 783f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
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
            }
        }.build()
        return _StylusPencil!!
    }

@Suppress("ObjectPropertyName")
private var _StylusPencil: ImageVector? = null
