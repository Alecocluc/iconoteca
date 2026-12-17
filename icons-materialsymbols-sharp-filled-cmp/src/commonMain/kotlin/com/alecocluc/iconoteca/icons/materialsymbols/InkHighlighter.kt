package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.InkHighlighter: ImageVector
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
                moveTo(70f, 840f)
                lineTo(190f, 720f)
                lineTo(152f, 682f)
                lineTo(152f, 640f)
                lineTo(396f, 396f)
                lineTo(596f, 596f)
                lineTo(353f, 839f)
                lineTo(310f, 839f)
                lineTo(268f, 797f)
                lineTo(225f, 840f)
                lineTo(70f, 840f)
                close()
                moveTo(439f, 353f)
                lineTo(698f, 94f)
                lineTo(898f, 294f)
                lineTo(639f, 553f)
                lineTo(439f, 353f)
                close()
            }
        }.build()
        return _InkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighter: ImageVector? = null
