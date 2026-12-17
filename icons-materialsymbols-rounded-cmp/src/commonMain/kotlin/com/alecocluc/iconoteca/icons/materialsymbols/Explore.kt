package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Explore: ImageVector
    get() {
        if (_Explore != null) {
            return _Explore!!
        }
        _Explore = ImageVector.Builder(
            name = "Explore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 649f)
                lineTo(543f, 583f)
                quadTo(557f, 578f, 567f, 568f)
                quadTo(577f, 558f, 582f, 544f)
                lineTo(648f, 331f)
                quadTo(651f, 322.36f, 644.5f, 315.68f)
                quadTo(638f, 309f, 629f, 312f)
                lineTo(416f, 378f)
                quadTo(402f, 383f, 392f, 393f)
                quadTo(382f, 403f, 377f, 417f)
                lineTo(311f, 630f)
                quadTo(308f, 638.64f, 314.5f, 645.32f)
                quadTo(321f, 652f, 330f, 649f)
                close()
                moveTo(479.76f, 520f)
                quadTo(463f, 520f, 451.5f, 508.26f)
                quadTo(440f, 496.53f, 440f, 479.76f)
                quadTo(440f, 463f, 451.74f, 451.5f)
                quadTo(463.47f, 440f, 480.24f, 440f)
                quadTo(497f, 440f, 508.5f, 451.74f)
                quadTo(520f, 463.47f, 520f, 480.24f)
                quadTo(520f, 497f, 508.26f, 508.5f)
                quadTo(496.53f, 520f, 479.76f, 520f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480.49f, 820f)
                quadTo(622f, 820f, 721f, 720.51f)
                quadTo(820f, 621.03f, 820f, 479.51f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480.49f, 140f)
                quadTo(338.97f, 140f, 239.49f, 239f)
                quadTo(140f, 338f, 140f, 479.51f)
                quadTo(140f, 621.03f, 239.49f, 720.51f)
                quadTo(338.97f, 820f, 480.49f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Explore!!
    }

@Suppress("ObjectPropertyName")
private var _Explore: ImageVector? = null
