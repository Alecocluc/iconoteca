package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VideoLibrary: ImageVector
    get() {
        if (_VideoLibrary != null) {
            return _VideoLibrary!!
        }
        _VideoLibrary = ImageVector.Builder(
            name = "VideoLibrary",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(655f, 439f)
                quadTo(666f, 432f, 666f, 420f)
                quadTo(666f, 408f, 655f, 401f)
                lineTo(459f, 275f)
                quadTo(448f, 267f, 436f, 273.5f)
                quadTo(424f, 280f, 424f, 294f)
                lineTo(424f, 546f)
                quadTo(424f, 560f, 436f, 566.5f)
                quadTo(448f, 573f, 459f, 565f)
                lineTo(655f, 439f)
                close()
                moveTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 230f)
                quadTo(80f, 217f, 88.5f, 208.5f)
                quadTo(97f, 200f, 110f, 200f)
                quadTo(123f, 200f, 131.5f, 208.5f)
                quadTo(140f, 217f, 140f, 230f)
                lineTo(140f, 820f)
                lineTo(730f, 820f)
                quadTo(743f, 820f, 751.5f, 828.5f)
                quadTo(760f, 837f, 760f, 850f)
                quadTo(760f, 863f, 751.5f, 871.5f)
                quadTo(743f, 880f, 730f, 880f)
                lineTo(140f, 880f)
                close()
            }
        }.build()
        return _VideoLibrary!!
    }

@Suppress("ObjectPropertyName")
private var _VideoLibrary: ImageVector? = null
