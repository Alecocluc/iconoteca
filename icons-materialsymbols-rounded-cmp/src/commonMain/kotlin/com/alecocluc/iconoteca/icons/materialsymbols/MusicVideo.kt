package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MusicVideo: ImageVector
    get() {
        if (_MusicVideo != null) {
            return _MusicVideo!!
        }
        _MusicVideo = ImageVector.Builder(
            name = "MusicVideo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(494f, 643.5f)
                quadTo(520f, 617f, 520f, 580f)
                lineTo(520f, 362f)
                lineTo(591.75f, 362f)
                quadTo(607f, 362f, 617.5f, 351.71f)
                quadTo(628f, 341.42f, 628f, 326.21f)
                quadTo(628f, 311f, 617.68f, 300.5f)
                quadTo(607.35f, 290f, 592.09f, 290f)
                lineTo(520.26f, 290f)
                quadTo(505f, 290f, 494.5f, 300.35f)
                quadTo(484f, 310.7f, 484f, 326f)
                lineTo(484f, 506f)
                quadTo(474f, 499f, 458.5f, 494.5f)
                quadTo(443f, 490f, 430f, 490f)
                quadTo(392.2f, 490f, 366.1f, 516.5f)
                quadTo(340f, 543f, 340f, 580f)
                quadTo(340f, 617f, 366.14f, 643.5f)
                quadTo(392.28f, 670f, 430.14f, 670f)
                quadTo(468f, 670f, 494f, 643.5f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _MusicVideo!!
    }

@Suppress("ObjectPropertyName")
private var _MusicVideo: ImageVector? = null
