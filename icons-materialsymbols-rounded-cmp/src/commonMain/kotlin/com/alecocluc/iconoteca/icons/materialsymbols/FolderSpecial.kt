package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderSpecial: ImageVector
    get() {
        if (_FolderSpecial != null) {
            return _FolderSpecial!!
        }
        _FolderSpecial = ImageVector.Builder(
            name = "FolderSpecial",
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
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(595.5f, 598f)
                lineTo(665f, 646f)
                quadTo(670f, 649f, 674f, 646.07f)
                quadTo(678f, 643.13f, 676f, 638f)
                lineTo(650f, 553f)
                lineTo(721f, 493f)
                quadTo(725f, 489.39f, 723f, 484.69f)
                quadTo(721f, 480f, 716f, 480f)
                lineTo(631f, 480f)
                lineTo(603f, 397f)
                quadTo(601f, 392f, 596f, 392f)
                quadTo(591f, 392f, 589f, 397f)
                lineTo(560f, 480f)
                lineTo(475f, 480f)
                quadTo(470f, 480f, 468f, 484.69f)
                quadTo(466f, 489.39f, 470f, 493f)
                lineTo(541f, 553f)
                lineTo(514f, 638f)
                quadTo(512f, 643f, 516.5f, 646.5f)
                quadTo(521f, 650f, 526f, 647f)
                lineTo(595.5f, 598f)
                close()
            }
        }.build()
        return _FolderSpecial!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSpecial: ImageVector? = null
