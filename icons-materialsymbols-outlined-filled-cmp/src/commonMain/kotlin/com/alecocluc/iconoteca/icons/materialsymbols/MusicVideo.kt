package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MusicVideo: ImageVector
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
                lineTo(628f, 362f)
                lineTo(628f, 290f)
                lineTo(484f, 290f)
                lineTo(484f, 506f)
                quadTo(474f, 499f, 458.5f, 494.5f)
                quadTo(443f, 490f, 430f, 490f)
                quadTo(392f, 490f, 366f, 516.5f)
                quadTo(340f, 543f, 340f, 580f)
                quadTo(340f, 617f, 366f, 643.5f)
                quadTo(392f, 670f, 430f, 670f)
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
            }
        }.build()
        return _MusicVideo!!
    }

@Suppress("ObjectPropertyName")
private var _MusicVideo: ImageVector? = null
