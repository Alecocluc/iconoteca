package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NoteStack: ImageVector
    get() {
        if (_NoteStack != null) {
            return _NoteStack!!
        }
        _NoteStack = ImageVector.Builder(
            name = "NoteStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 880f)
                lineTo(280f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(340f, 820f)
                lineTo(648f, 820f)
                lineTo(648f, 648f)
                lineTo(820f, 648f)
                lineTo(820f, 340f)
                lineTo(340f, 340f)
                lineTo(340f, 820f)
                close()
                moveTo(176f, 767f)
                lineTo(71f, 176f)
                lineTo(662f, 71f)
                lineTo(688f, 220f)
                lineTo(628f, 220f)
                lineTo(614f, 141f)
                lineTo(141f, 224f)
                lineTo(220f, 674f)
                lineTo(220f, 759f)
                lineTo(176f, 767f)
                close()
                moveTo(580f, 580f)
                close()
            }
        }.build()
        return _NoteStack!!
    }

@Suppress("ObjectPropertyName")
private var _NoteStack: ImageVector? = null
