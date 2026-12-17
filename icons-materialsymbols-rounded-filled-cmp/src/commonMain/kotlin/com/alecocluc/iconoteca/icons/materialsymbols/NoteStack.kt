package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NoteStack: ImageVector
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
                moveTo(280f, 820f)
                lineTo(280f, 340f)
                quadTo(280f, 315f, 297.5f, 297.5f)
                quadTo(315f, 280f, 340f, 280f)
                lineTo(820f, 280f)
                quadTo(845f, 280f, 862.5f, 297.5f)
                quadTo(880f, 315f, 880f, 340f)
                lineTo(880f, 655f)
                quadTo(880f, 667f, 875f, 678.5f)
                quadTo(870f, 690f, 862f, 698f)
                lineTo(698f, 862f)
                quadTo(690f, 870f, 678.5f, 875f)
                quadTo(667f, 880f, 655f, 880f)
                lineTo(340f, 880f)
                quadTo(315f, 880f, 297.5f, 862.5f)
                quadTo(280f, 845f, 280f, 820f)
                close()
                moveTo(81f, 235f)
                quadTo(76f, 210f, 90.5f, 190.5f)
                quadTo(105f, 171f, 130f, 166f)
                lineTo(603f, 82f)
                quadTo(628f, 77f, 647.5f, 91f)
                quadTo(667f, 105f, 672f, 130f)
                lineTo(688f, 220f)
                lineTo(341f, 220f)
                quadTo(290f, 220f, 255f, 255f)
                quadTo(220f, 290f, 220f, 340f)
                lineTo(220f, 757f)
                quadTo(200f, 755f, 185f, 742f)
                quadTo(170f, 729f, 166f, 708f)
                lineTo(81f, 235f)
                close()
                moveTo(820f, 648f)
                lineTo(678f, 648f)
                quadTo(665f, 648f, 656.5f, 656.5f)
                quadTo(648f, 665f, 648f, 678f)
                lineTo(648f, 820f)
                lineTo(820f, 648f)
                close()
            }
        }.build()
        return _NoteStack!!
    }

@Suppress("ObjectPropertyName")
private var _NoteStack: ImageVector? = null
