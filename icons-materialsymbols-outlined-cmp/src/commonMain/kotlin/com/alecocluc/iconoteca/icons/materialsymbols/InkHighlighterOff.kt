package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InkHighlighterOff: ImageVector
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
                lineTo(655f, 137f)
                quadTo(672f, 120f, 698f, 120f)
                quadTo(724f, 120f, 741f, 137f)
                lineTo(853f, 249f)
                quadTo(870f, 266f, 869.5f, 294.5f)
                quadTo(869f, 323f, 852f, 340f)
                lineTo(636f, 556f)
                close()
                moveTo(817f, 905f)
                lineTo(552f, 640f)
                lineTo(384f, 808f)
                quadTo(365f, 827f, 331.5f, 827f)
                quadTo(298f, 827f, 279f, 808f)
                lineTo(268f, 797f)
                lineTo(225f, 840f)
                lineTo(70f, 840f)
                lineTo(190f, 720f)
                lineTo(186f, 716f)
                quadTo(164f, 694f, 164.5f, 660.5f)
                quadTo(165f, 627f, 187f, 605f)
                lineTo(352f, 440f)
                lineTo(55f, 143f)
                lineTo(97f, 101f)
                lineTo(859f, 863f)
                lineTo(817f, 905f)
                close()
                moveTo(217f, 660f)
                lineTo(332f, 775f)
                lineTo(510f, 597f)
                lineTo(395f, 482f)
                lineTo(217f, 660f)
                close()
                moveTo(536f, 456f)
                close()
                moveTo(452f, 540f)
                close()
            }
        }.build()
        return _InkHighlighterOff!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighterOff: ImageVector? = null
