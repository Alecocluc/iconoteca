package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FolderOff: ImageVector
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
                moveTo(829f, 730f)
                lineTo(357f, 258f)
                quadTo(330f, 231f, 344.5f, 195.5f)
                quadTo(359f, 160f, 397f, 160f)
                quadTo(408f, 160f, 419f, 164.5f)
                quadTo(430f, 169f, 438f, 177f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 709f)
                quadTo(880f, 729f, 861.5f, 736.5f)
                quadTo(843f, 744f, 829f, 730f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(174f, 160f)
                lineTo(234f, 220f)
                lineTo(150f, 220f)
                lineTo(77f, 147f)
                quadTo(68f, 138f, 68f, 126f)
                quadTo(68f, 114f, 77f, 105f)
                quadTo(86f, 96f, 98f, 96f)
                quadTo(110f, 96f, 119f, 105f)
                lineTo(883f, 869f)
                quadTo(892f, 878f, 892f, 890f)
                quadTo(892f, 902f, 883f, 911f)
                quadTo(874f, 920f, 862f, 920f)
                quadTo(850f, 920f, 841f, 911f)
                lineTo(730f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _FolderOff!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOff: ImageVector? = null
