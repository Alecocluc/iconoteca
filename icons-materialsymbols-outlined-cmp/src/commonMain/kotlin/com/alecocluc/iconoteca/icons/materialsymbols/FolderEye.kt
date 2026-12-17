package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FolderEye: ImageVector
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
                quadTo(866f, 594f, 851f, 583.5f)
                quadTo(836f, 573f, 820f, 564f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(321f, 740f)
                lineTo(321f, 800f)
                lineTo(140f, 800f)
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
                moveTo(766f, 830.5f)
                quadTo(819f, 801f, 853f, 750f)
                quadTo(819f, 699f, 766f, 669.5f)
                quadTo(713f, 640f, 651f, 640f)
                quadTo(589f, 640f, 536f, 669.5f)
                quadTo(483f, 699f, 449f, 750f)
                quadTo(483f, 801f, 536f, 830.5f)
                quadTo(589f, 860f, 651f, 860f)
                quadTo(713f, 860f, 766f, 830.5f)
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
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 564f)
                lineTo(140f, 520f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _FolderEye!!
    }

@Suppress("ObjectPropertyName")
private var _FolderEye: ImageVector? = null
