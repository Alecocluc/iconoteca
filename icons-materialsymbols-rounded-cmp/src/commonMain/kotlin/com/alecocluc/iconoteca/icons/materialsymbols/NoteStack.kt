package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoteStack: ImageVector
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
                moveTo(340f, 340f)
                lineTo(340f, 820f)
                lineTo(648f, 820f)
                lineTo(648f, 678f)
                quadTo(648f, 665.25f, 656.63f, 656.62f)
                quadTo(665.25f, 648f, 678f, 648f)
                lineTo(820f, 648f)
                lineTo(820f, 340f)
                lineTo(340f, 340f)
                close()
                moveTo(580f, 580f)
                close()
                moveTo(280f, 820f)
                lineTo(280f, 340f)
                quadTo(280f, 314.94f, 297.5f, 297.47f)
                quadTo(315f, 280f, 340f, 280f)
                lineTo(820f, 280f)
                quadTo(844.75f, 280f, 862.38f, 297.62f)
                quadTo(880f, 315.25f, 880f, 340f)
                lineTo(880f, 655f)
                quadTo(880f, 667.44f, 875f, 678.72f)
                quadTo(870f, 690f, 862f, 698f)
                lineTo(698f, 862f)
                quadTo(690f, 870f, 678.72f, 875f)
                quadTo(667.44f, 880f, 655f, 880f)
                lineTo(340f, 880f)
                quadTo(315.25f, 880f, 297.63f, 862.37f)
                quadTo(280f, 844.75f, 280f, 820f)
                close()
                moveTo(81f, 235f)
                quadTo(76f, 210f, 90.5f, 190.5f)
                quadTo(105f, 171f, 130f, 166f)
                lineTo(603f, 82f)
                quadTo(627f, 77f, 647f, 91.5f)
                quadTo(667f, 106f, 672f, 130f)
                lineTo(682f, 185f)
                quadTo(684f, 199f, 676.5f, 208f)
                quadTo(669f, 217f, 658f, 219f)
                quadTo(647f, 221f, 636.5f, 215.5f)
                quadTo(626f, 210f, 624f, 196f)
                lineTo(614f, 141f)
                lineTo(141f, 224f)
                lineTo(215f, 647f)
                quadTo(217f, 658f, 211f, 668f)
                quadTo(205f, 678f, 194f, 681f)
                quadTo(181f, 684f, 170f, 677.5f)
                quadTo(159f, 671f, 157f, 658f)
                lineTo(81f, 235f)
                close()
            }
        }.build()
        return _NoteStack!!
    }

@Suppress("ObjectPropertyName")
private var _NoteStack: ImageVector? = null
