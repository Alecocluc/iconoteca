package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SlabSerif: ImageVector
    get() {
        if (_SlabSerif != null) {
            return _SlabSerif!!
        }
        _SlabSerif = ImageVector.Builder(
            name = "SlabSerif",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(341f, 660f)
                lineTo(377f, 565f)
                lineTo(576f, 565f)
                lineTo(613f, 660f)
                lineTo(559f, 660f)
                quadTo(546f, 660f, 537.5f, 668.5f)
                quadTo(529f, 677f, 529f, 690f)
                quadTo(529f, 703f, 537.5f, 711.5f)
                quadTo(546f, 720f, 559f, 720f)
                lineTo(700f, 720f)
                quadTo(713f, 720f, 721.5f, 711.5f)
                quadTo(730f, 703f, 730f, 690f)
                quadTo(730f, 677f, 721.5f, 668.5f)
                quadTo(713f, 660f, 700f, 660f)
                lineTo(689f, 660f)
                lineTo(532f, 265f)
                quadTo(527f, 254f, 517.5f, 247f)
                quadTo(508f, 240f, 496f, 240f)
                lineTo(465f, 240f)
                quadTo(453f, 240f, 443f, 247f)
                quadTo(433f, 254f, 428f, 265f)
                lineTo(272f, 660f)
                lineTo(260f, 660f)
                quadTo(247f, 660f, 238.5f, 668.5f)
                quadTo(230f, 677f, 230f, 690f)
                quadTo(230f, 703f, 238.5f, 711.5f)
                quadTo(247f, 720f, 260f, 720f)
                lineTo(396f, 720f)
                quadTo(409f, 720f, 417.5f, 711.5f)
                quadTo(426f, 703f, 426f, 690f)
                quadTo(426f, 677f, 417f, 668.5f)
                quadTo(408f, 660f, 395f, 660f)
                lineTo(341f, 660f)
                close()
                moveTo(400f, 505f)
                lineTo(471f, 320f)
                lineTo(481f, 320f)
                lineTo(553f, 505f)
                lineTo(400f, 505f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _SlabSerif!!
    }

@Suppress("ObjectPropertyName")
private var _SlabSerif: ImageVector? = null
