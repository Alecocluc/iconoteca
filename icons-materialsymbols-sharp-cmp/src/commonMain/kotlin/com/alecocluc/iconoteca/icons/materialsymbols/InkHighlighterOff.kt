package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.InkHighlighterOff: ImageVector
    get() {
        if (_InkHighlighterOff != null) {
            return _InkHighlighterOff!!
        }
        _InkHighlighterOff = ImageVector.Builder(
            name = "InkHighlighterOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(636f, 556f)
                lineTo(593f, 514f)
                lineTo(810f, 297f)
                lineTo(695f, 182f)
                lineTo(478f, 399f)
                lineTo(436f, 356f)
                lineTo(698f, 94f)
                lineTo(898f, 294f)
                lineTo(636f, 556f)
                close()
                moveTo(332f, 775f)
                lineTo(510f, 597f)
                lineTo(395f, 482f)
                lineTo(217f, 660f)
                lineTo(332f, 775f)
                close()
                moveTo(452f, 540f)
                close()
                moveTo(536f, 456f)
                close()
                moveTo(817f, 905f)
                lineTo(552f, 640f)
                lineTo(353f, 839f)
                lineTo(310f, 839f)
                lineTo(268f, 797f)
                lineTo(225f, 840f)
                lineTo(70f, 840f)
                lineTo(190f, 720f)
                lineTo(152f, 682f)
                lineTo(152f, 640f)
                lineTo(352f, 440f)
                lineTo(55f, 143f)
                lineTo(97f, 101f)
                lineTo(859f, 863f)
                lineTo(817f, 905f)
                close()
            }
        }.build()
        return _InkHighlighterOff!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighterOff: ImageVector? = null
