package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StylusHighlighter: ImageVector
    get() {
        if (_StylusHighlighter != null) {
            return _StylusHighlighter!!
        }
        _StylusHighlighter = ImageVector.Builder(
            name = "StylusHighlighter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311f, 634f)
                quadTo(298f, 634f, 289.5f, 625.5f)
                quadTo(281f, 617f, 281f, 604f)
                lineTo(281f, 180f)
                quadTo(281f, 155f, 298.5f, 137.5f)
                quadTo(316f, 120f, 341f, 120f)
                quadTo(348f, 120f, 354.5f, 121.5f)
                quadTo(361f, 123f, 367f, 126f)
                lineTo(644f, 260f)
                quadTo(660f, 268f, 669f, 282.5f)
                quadTo(678f, 297f, 678f, 314f)
                lineTo(678f, 604f)
                quadTo(678f, 617f, 669.5f, 625.5f)
                quadTo(661f, 634f, 648f, 634f)
                lineTo(311f, 634f)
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
        return _StylusHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _StylusHighlighter: ImageVector? = null
