package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FolderEye: ImageVector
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
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 606f)
                quadTo(832f, 565f, 773.1f, 542.5f)
                quadTo(714.21f, 520f, 651f, 520f)
                quadTo(523f, 520f, 428.5f, 600.5f)
                quadTo(334f, 681f, 299f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(650.75f, 920f)
                quadTo(563f, 920f, 490f, 875f)
                quadTo(417f, 830f, 382f, 750f)
                quadTo(417f, 670f, 490f, 625f)
                quadTo(563f, 580f, 651f, 580f)
                quadTo(739f, 580f, 812f, 625f)
                quadTo(885f, 670f, 920f, 750.5f)
                quadTo(887f, 831f, 812.75f, 875.5f)
                quadTo(738.5f, 920f, 650.75f, 920f)
                close()
                moveTo(715f, 813.86f)
                quadTo(741f, 787.72f, 741f, 749.86f)
                quadTo(741f, 712f, 714.86f, 686f)
                quadTo(688.72f, 660f, 650.86f, 660f)
                quadTo(613f, 660f, 587f, 686.14f)
                quadTo(561f, 712.28f, 561f, 750.14f)
                quadTo(561f, 788f, 587.14f, 814f)
                quadTo(613.28f, 840f, 651.14f, 840f)
                quadTo(689f, 840f, 715f, 813.86f)
                close()
                moveTo(615.5f, 785.38f)
                quadTo(601f, 770.76f, 601f, 749.88f)
                quadTo(601f, 729f, 615.62f, 714.5f)
                quadTo(630.24f, 700f, 651.12f, 700f)
                quadTo(672f, 700f, 686.5f, 714.62f)
                quadTo(701f, 729.24f, 701f, 750.12f)
                quadTo(701f, 771f, 686.38f, 785.5f)
                quadTo(671.76f, 800f, 650.88f, 800f)
                quadTo(630f, 800f, 615.5f, 785.38f)
                close()
            }
        }.build()
        return _FolderEye!!
    }

@Suppress("ObjectPropertyName")
private var _FolderEye: ImageVector? = null
