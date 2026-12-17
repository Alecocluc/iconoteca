package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FolderCheck2: ImageVector
    get() {
        if (_FolderCheck2 != null) {
            return _FolderCheck2!!
        }
        _FolderCheck2 = ImageVector.Builder(
            name = "FolderCheck2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(862.5f, 587.5f)
                quadTo(919f, 644f, 919f, 725f)
                quadTo(919f, 806f, 862.5f, 862.5f)
                quadTo(806f, 919f, 725f, 919f)
                quadTo(644f, 919f, 587.5f, 862.5f)
                quadTo(531f, 806f, 531f, 725f)
                quadTo(531f, 644f, 587.5f, 587.5f)
                quadTo(644f, 531f, 725f, 531f)
                quadTo(806f, 531f, 862.5f, 587.5f)
                close()
                moveTo(471f, 740f)
                quadTo(472f, 756f, 474.5f, 771f)
                quadTo(477f, 786f, 482f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 524f)
                quadTo(847f, 498f, 807f, 484.5f)
                quadTo(767f, 471f, 725f, 471f)
                quadTo(615f, 471f, 539.5f, 550.5f)
                quadTo(464f, 630f, 471f, 740f)
                close()
                moveTo(698f, 810f)
                lineTo(839f, 668f)
                lineTo(811f, 640f)
                lineTo(698f, 754f)
                lineTo(639f, 694f)
                lineTo(611f, 723f)
                lineTo(698f, 810f)
                close()
            }
        }.build()
        return _FolderCheck2!!
    }

@Suppress("ObjectPropertyName")
private var _FolderCheck2: ImageVector? = null
