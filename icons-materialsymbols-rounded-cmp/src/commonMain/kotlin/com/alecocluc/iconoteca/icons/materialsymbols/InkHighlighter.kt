package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.InkHighlighter: ImageVector
    get() {
        if (_InkHighlighter != null) {
            return _InkHighlighter!!
        }
        _InkHighlighter = ImageVector.Builder(
            name = "InkHighlighter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(554f, 553f)
                lineTo(439f, 438f)
                lineTo(217f, 660f)
                lineTo(332f, 775f)
                lineTo(554f, 553f)
                close()
                moveTo(482f, 395f)
                lineTo(597f, 510f)
                lineTo(810f, 297f)
                lineTo(695f, 182f)
                lineTo(482f, 395f)
                close()
                moveTo(418f, 374f)
                lineTo(618f, 574f)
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
                lineTo(418f, 374f)
                close()
                moveTo(418f, 374f)
                lineTo(655f, 137f)
                quadTo(672f, 120f, 698f, 120f)
                quadTo(724f, 120f, 741f, 137f)
                lineTo(853f, 249f)
                quadTo(870f, 266f, 869.5f, 294.5f)
                quadTo(869f, 323f, 852f, 340f)
                lineTo(618f, 574f)
                lineTo(418f, 374f)
                close()
            }
        }.build()
        return _InkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighter: ImageVector? = null
