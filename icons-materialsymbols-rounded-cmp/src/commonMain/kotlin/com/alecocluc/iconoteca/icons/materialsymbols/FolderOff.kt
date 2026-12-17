package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderOff: ImageVector
    get() {
        if (_FolderOff != null) {
            return _FolderOff!!
        }
        _FolderOff = ImageVector.Builder(
            name = "FolderOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 280f)
                lineTo(880f, 709f)
                quadTo(880f, 724f, 870.68f, 731.5f)
                quadTo(861.36f, 739f, 850.18f, 739f)
                quadTo(839f, 739f, 829.5f, 731.32f)
                quadTo(820f, 723.63f, 820f, 709f)
                lineTo(820f, 280f)
                lineTo(451f, 280f)
                quadTo(438.56f, 280f, 427.28f, 275f)
                quadTo(416f, 270f, 407.78f, 261.78f)
                lineTo(357f, 211f)
                quadTo(346f, 200f, 347.5f, 188.5f)
                quadTo(349f, 177f, 357f, 169f)
                quadTo(365f, 161f, 377.07f, 159.5f)
                quadTo(389.14f, 158f, 399.7f, 169.22f)
                lineTo(451f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(174f, 160f)
                lineTo(234f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(670f, 740f)
                lineTo(77f, 147f)
                quadTo(68f, 138f, 68f, 126f)
                quadTo(68f, 114f, 77f, 105f)
                quadTo(86f, 96f, 98f, 96f)
                quadTo(110f, 96f, 119f, 105f)
                lineTo(883f, 869f)
                quadTo(892f, 878f, 892f, 890f)
                quadTo(892f, 902f, 883f, 911.39f)
                quadTo(874f, 920f, 862f, 920f)
                quadTo(850f, 920f, 841f, 911f)
                lineTo(730f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(410f, 480f)
                close()
                moveTo(570f, 470f)
                close()
            }
        }.build()
        return _FolderOff!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOff: ImageVector? = null
