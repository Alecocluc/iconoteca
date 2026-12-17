package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StylusPencil: ImageVector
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
                moveTo(289f, 634f)
                quadTo(273f, 634f, 264f, 621f)
                quadTo(255f, 608f, 261f, 593f)
                lineTo(438f, 140f)
                quadTo(442f, 131f, 450f, 125.5f)
                quadTo(458f, 120f, 468f, 120f)
                lineTo(492f, 120f)
                quadTo(502f, 120f, 510f, 125.5f)
                quadTo(518f, 131f, 522f, 140f)
                lineTo(699f, 593f)
                quadTo(705f, 608f, 696f, 621f)
                quadTo(687f, 634f, 671f, 634f)
                lineTo(289f, 634f)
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
                moveTo(203f, 840f)
                quadTo(187f, 840f, 178.5f, 827.5f)
                quadTo(170f, 815f, 175f, 800f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 208f, 747.5f)
                quadTo(227f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733f, 734f, 752f, 747.5f)
                quadTo(771f, 761f, 779f, 783f)
                lineTo(785f, 800f)
                quadTo(790f, 815f, 781.5f, 827.5f)
                quadTo(773f, 840f, 757f, 840f)
                lineTo(203f, 840f)
                close()
            }
        }.build()
        return _StylusPencil!!
    }

@Suppress("ObjectPropertyName")
private var _StylusPencil: ImageVector? = null
