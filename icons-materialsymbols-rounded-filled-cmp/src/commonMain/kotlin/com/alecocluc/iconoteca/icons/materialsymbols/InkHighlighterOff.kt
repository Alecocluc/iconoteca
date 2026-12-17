package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InkHighlighterOff: ImageVector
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
                moveTo(741f, 137f)
                lineTo(853f, 249f)
                quadTo(870f, 266f, 869.5f, 294.5f)
                quadTo(869f, 323f, 852f, 340f)
                lineTo(657f, 535f)
                quadTo(648f, 544f, 635.5f, 544f)
                quadTo(623f, 544f, 614f, 535f)
                lineTo(457f, 378f)
                quadTo(448f, 369f, 448f, 356.5f)
                quadTo(448f, 344f, 457f, 335f)
                lineTo(655f, 137f)
                quadTo(672f, 120f, 698f, 120f)
                quadTo(724f, 120f, 741f, 137f)
                close()
                moveTo(838f, 884f)
                quadTo(829f, 893f, 817f, 893f)
                quadTo(805f, 893f, 796f, 884f)
                lineTo(552f, 640f)
                lineTo(384f, 808f)
                quadTo(365f, 827f, 331.5f, 827f)
                quadTo(298f, 827f, 279f, 808f)
                lineTo(268f, 797f)
                lineTo(243f, 822f)
                quadTo(235f, 830f, 223.5f, 835f)
                quadTo(212f, 840f, 200f, 840f)
                lineTo(106f, 840f)
                quadTo(96f, 840f, 92.5f, 830.5f)
                quadTo(89f, 821f, 96f, 814f)
                lineTo(190f, 720f)
                lineTo(186f, 716f)
                quadTo(164f, 694f, 164.5f, 660.5f)
                quadTo(165f, 627f, 187f, 605f)
                lineTo(352f, 440f)
                lineTo(76f, 164f)
                quadTo(67f, 155f, 67f, 143f)
                quadTo(67f, 131f, 76f, 122f)
                quadTo(85f, 113f, 97f, 113f)
                quadTo(109f, 113f, 118f, 122f)
                lineTo(838f, 842f)
                quadTo(847f, 851f, 847f, 863f)
                quadTo(847f, 875f, 838f, 884f)
                close()
            }
        }.build()
        return _InkHighlighterOff!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighterOff: ImageVector? = null
