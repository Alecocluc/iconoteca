package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.InkHighlighter: ImageVector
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
                lineTo(496f, 496f)
                lineTo(439f, 438f)
                lineTo(217f, 660f)
                lineTo(332f, 775f)
                lineTo(554f, 553f)
                close()
                moveTo(482f, 395f)
                lineTo(539f, 453f)
                lineTo(597f, 510f)
                lineTo(810f, 297f)
                lineTo(695f, 182f)
                lineTo(482f, 395f)
                close()
                moveTo(70f, 840f)
                lineTo(190f, 720f)
                lineTo(152f, 682f)
                lineTo(152f, 640f)
                lineTo(418f, 374f)
                lineTo(618f, 574f)
                lineTo(353f, 839f)
                lineTo(310f, 839f)
                lineTo(268f, 797f)
                lineTo(225f, 840f)
                lineTo(70f, 840f)
                close()
                moveTo(418f, 374f)
                lineTo(698f, 94f)
                lineTo(898f, 294f)
                lineTo(618f, 574f)
                lineTo(418f, 374f)
                close()
            }
        }.build()
        return _InkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighter: ImageVector? = null
