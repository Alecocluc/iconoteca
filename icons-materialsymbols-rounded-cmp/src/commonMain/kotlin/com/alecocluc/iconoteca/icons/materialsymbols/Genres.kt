package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Genres: ImageVector
    get() {
        if (_Genres != null) {
            return _Genres!!
        }
        _Genres = ImageVector.Builder(
            name = "Genres",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(484f, 692.42f)
                quadTo(519f, 656.83f, 519f, 606f)
                lineTo(519f, 291f)
                lineTo(611f, 291f)
                quadTo(623.75f, 291f, 632.38f, 282.32f)
                quadTo(641f, 273.65f, 641f, 260.82f)
                quadTo(641f, 248f, 632.38f, 239.5f)
                quadTo(623.75f, 231f, 611f, 231f)
                lineTo(504f, 231f)
                quadTo(491.25f, 231f, 482.63f, 239.62f)
                quadTo(474f, 248.25f, 474f, 261f)
                lineTo(474f, 506f)
                quadTo(457f, 495f, 437.5f, 489.5f)
                quadTo(418f, 484f, 398f, 484f)
                quadTo(347.17f, 484f, 311.58f, 519.62f)
                quadTo(276f, 555.24f, 276f, 606.12f)
                quadTo(276f, 657f, 311.62f, 692.5f)
                quadTo(347.24f, 728f, 398.12f, 728f)
                quadTo(449f, 728f, 484f, 692.42f)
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
                moveTo(480.5f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 479.5f)
                quadTo(820f, 338f, 721.19f, 239f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480.5f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Genres!!
    }

@Suppress("ObjectPropertyName")
private var _Genres: ImageVector? = null
