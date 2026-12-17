package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FeaturedPlayList: ImageVector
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
                moveTo(267f, 506f)
                lineTo(568f, 506f)
                quadTo(580.75f, 506f, 589.38f, 497.32f)
                quadTo(598f, 488.65f, 598f, 475.82f)
                quadTo(598f, 463f, 589.38f, 454.5f)
                quadTo(580.75f, 446f, 568f, 446f)
                lineTo(267f, 446f)
                quadTo(254.25f, 446f, 245.63f, 454.68f)
                quadTo(237f, 463.35f, 237f, 476.18f)
                quadTo(237f, 489f, 245.63f, 497.5f)
                quadTo(254.25f, 506f, 267f, 506f)
                close()
                moveTo(267f, 377f)
                lineTo(568f, 377f)
                quadTo(580.75f, 377f, 589.38f, 368.32f)
                quadTo(598f, 359.65f, 598f, 346.82f)
                quadTo(598f, 334f, 589.38f, 325.5f)
                quadTo(580.75f, 317f, 568f, 317f)
                lineTo(267f, 317f)
                quadTo(254.25f, 317f, 245.63f, 325.68f)
                quadTo(237f, 334.35f, 237f, 347.18f)
                quadTo(237f, 360f, 245.63f, 368.5f)
                quadTo(254.25f, 377f, 267f, 377f)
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
        return _FeaturedPlayList!!
    }

@Suppress("ObjectPropertyName")
private var _FeaturedPlayList: ImageVector? = null
