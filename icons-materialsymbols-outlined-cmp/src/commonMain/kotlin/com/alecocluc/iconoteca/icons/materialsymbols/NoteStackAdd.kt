package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoteStackAdd: ImageVector
    get() {
        if (_NoteStackAdd != null) {
            return _NoteStackAdd!!
        }
        _NoteStackAdd = ImageVector.Builder(
            name = "NoteStackAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 820f)
                lineTo(280f, 340f)
                quadTo(280f, 314.94f, 297.5f, 297.47f)
                quadTo(315f, 280f, 340f, 280f)
                lineTo(820f, 280f)
                quadTo(844.75f, 280f, 862.38f, 297.62f)
                quadTo(880f, 315.25f, 880f, 340f)
                lineTo(880f, 680f)
                lineTo(680f, 880f)
                lineTo(340f, 880f)
                quadTo(315.25f, 880f, 297.63f, 862.37f)
                quadTo(280f, 844.75f, 280f, 820f)
                close()
                moveTo(81f, 235f)
                quadTo(76f, 210f, 90.5f, 190.5f)
                quadTo(105f, 171f, 130f, 166f)
                lineTo(603f, 82f)
                quadTo(628f, 77f, 647.5f, 91f)
                quadTo(667f, 105f, 672f, 130f)
                lineTo(688f, 220f)
                lineTo(628f, 220f)
                lineTo(614f, 141f)
                lineTo(141f, 224f)
                lineTo(220f, 674f)
                lineTo(220f, 757f)
                quadTo(200f, 755f, 185f, 742f)
                quadTo(170f, 729f, 166f, 708f)
                lineTo(81f, 235f)
                close()
                moveTo(340f, 340f)
                lineTo(340f, 820f)
                lineTo(648f, 820f)
                lineTo(820f, 648f)
                lineTo(820f, 340f)
                lineTo(340f, 340f)
                close()
                moveTo(580f, 580f)
                close()
                moveTo(550f, 730f)
                lineTo(610f, 730f)
                lineTo(610f, 610f)
                lineTo(730f, 610f)
                lineTo(730f, 550f)
                lineTo(610f, 550f)
                lineTo(610f, 430f)
                lineTo(550f, 430f)
                lineTo(550f, 550f)
                lineTo(430f, 550f)
                lineTo(430f, 610f)
                lineTo(550f, 610f)
                lineTo(550f, 730f)
                close()
            }
        }.build()
        return _NoteStackAdd!!
    }

@Suppress("ObjectPropertyName")
private var _NoteStackAdd: ImageVector? = null
