package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FeaturedPlayList: ImageVector
    get() {
        if (_FeaturedPlayList != null) {
            return _FeaturedPlayList!!
        }
        _FeaturedPlayList = ImageVector.Builder(
            name = "FeaturedPlayList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237f, 506f)
                lineTo(598f, 506f)
                lineTo(598f, 446f)
                lineTo(237f, 446f)
                lineTo(237f, 506f)
                close()
                moveTo(237f, 377f)
                lineTo(598f, 377f)
                lineTo(598f, 317f)
                lineTo(237f, 317f)
                lineTo(237f, 377f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
        return _FeaturedPlayList!!
    }

@Suppress("ObjectPropertyName")
private var _FeaturedPlayList: ImageVector? = null
