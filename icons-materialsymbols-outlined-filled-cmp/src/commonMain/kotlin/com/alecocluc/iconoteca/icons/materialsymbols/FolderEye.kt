package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FolderEye: ImageVector
    get() {
        if (_FolderEye != null) {
            return _FolderEye!!
        }
        _FolderEye = ImageVector.Builder(
            name = "FolderEye",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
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
                lineTo(880f, 606f)
                quadTo(832f, 565f, 773f, 542.5f)
                quadTo(714f, 520f, 651f, 520f)
                quadTo(523f, 520f, 428.5f, 600.5f)
                quadTo(334f, 681f, 299f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(651f, 920f)
                quadTo(563f, 920f, 490f, 875f)
                quadTo(417f, 830f, 382f, 750f)
                quadTo(417f, 670f, 490f, 625f)
                quadTo(563f, 580f, 651f, 580f)
                quadTo(739f, 580f, 812f, 625f)
                quadTo(885f, 670f, 920f, 750f)
                quadTo(887f, 831f, 813f, 875.5f)
                quadTo(739f, 920f, 651f, 920f)
                close()
                moveTo(715f, 814f)
                quadTo(741f, 788f, 741f, 750f)
                quadTo(741f, 712f, 715f, 686f)
                quadTo(689f, 660f, 651f, 660f)
                quadTo(613f, 660f, 587f, 686f)
                quadTo(561f, 712f, 561f, 750f)
                quadTo(561f, 788f, 587f, 814f)
                quadTo(613f, 840f, 651f, 840f)
                quadTo(689f, 840f, 715f, 814f)
                close()
                moveTo(615.5f, 785.5f)
                quadTo(601f, 771f, 601f, 750f)
                quadTo(601f, 729f, 615.5f, 714.5f)
                quadTo(630f, 700f, 651f, 700f)
                quadTo(672f, 700f, 686.5f, 714.5f)
                quadTo(701f, 729f, 701f, 750f)
                quadTo(701f, 771f, 686.5f, 785.5f)
                quadTo(672f, 800f, 651f, 800f)
                quadTo(630f, 800f, 615.5f, 785.5f)
                close()
            }
        }.build()
        return _FolderEye!!
    }

@Suppress("ObjectPropertyName")
private var _FolderEye: ImageVector? = null
