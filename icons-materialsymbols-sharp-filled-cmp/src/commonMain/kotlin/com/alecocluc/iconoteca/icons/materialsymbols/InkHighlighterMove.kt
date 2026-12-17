package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.InkHighlighterMove: ImageVector
    get() {
        if (_InkHighlighterMove != null) {
            return _InkHighlighterMove!!
        }
        _InkHighlighterMove = ImageVector.Builder(
            name = "InkHighlighterMove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(240f, 720f)
                lineTo(202f, 682f)
                lineTo(202f, 640f)
                lineTo(446f, 396f)
                lineTo(646f, 596f)
                lineTo(403f, 839f)
                lineTo(360f, 839f)
                lineTo(318f, 797f)
                lineTo(275f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(489f, 353f)
                lineTo(748f, 94f)
                lineTo(948f, 294f)
                lineTo(689f, 553f)
                lineTo(489f, 353f)
                close()
                moveTo(617f, 140f)
                lineTo(280f, 140f)
                lineTo(280f, 80f)
                lineTo(677f, 80f)
                lineTo(617f, 140f)
                close()
                moveTo(457f, 300f)
                lineTo(160f, 300f)
                lineTo(160f, 240f)
                lineTo(517f, 240f)
                lineTo(457f, 300f)
                close()
                moveTo(297f, 460f)
                lineTo(40f, 460f)
                lineTo(40f, 400f)
                lineTo(357f, 400f)
                lineTo(297f, 460f)
                close()
            }
        }.build()
        return _InkHighlighterMove!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighterMove: ImageVector? = null
