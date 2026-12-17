package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SlowMotionVideo: ImageVector
    get() {
        if (_SlowMotionVideo != null) {
            return _SlowMotionVideo!!
        }
        _SlowMotionVideo = ImageVector.Builder(
            name = "SlowMotionVideo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 726f)
                quadTo(128f, 681f, 106.5f, 625.5f)
                quadTo(85f, 570f, 81f, 510f)
                lineTo(143f, 510f)
                quadTo(148f, 557f, 165f, 601f)
                quadTo(182f, 645f, 212f, 681f)
                lineTo(166f, 726f)
                close()
                moveTo(81f, 430f)
                quadTo(83f, 370f, 105.5f, 315f)
                quadTo(128f, 260f, 166f, 214f)
                lineTo(212f, 259f)
                quadTo(183f, 297f, 165.5f, 340f)
                quadTo(148f, 383f, 143f, 430f)
                lineTo(81f, 430f)
                close()
                moveTo(441f, 871f)
                quadTo(382f, 863f, 327f, 843f)
                quadTo(272f, 823f, 225f, 788f)
                lineTo(271f, 740f)
                quadTo(309f, 766f, 352f, 784.5f)
                quadTo(395f, 803f, 441f, 811f)
                lineTo(441f, 871f)
                close()
                moveTo(273f, 200f)
                lineTo(225f, 152f)
                quadTo(273f, 116f, 328.5f, 96.5f)
                quadTo(384f, 77f, 444f, 69f)
                lineTo(444f, 129f)
                quadTo(397f, 137f, 354f, 154.5f)
                quadTo(311f, 172f, 273f, 200f)
                close()
                moveTo(387f, 641f)
                lineTo(387f, 299f)
                lineTo(655f, 470f)
                lineTo(387f, 641f)
                close()
                moveTo(524f, 871f)
                lineTo(524f, 811f)
                quadTo(652f, 792f, 736f, 695.5f)
                quadTo(820f, 599f, 820f, 470f)
                quadTo(820f, 341f, 736f, 244.5f)
                quadTo(652f, 148f, 524f, 129f)
                lineTo(524f, 69f)
                quadTo(678f, 84f, 779f, 199.5f)
                quadTo(880f, 315f, 880f, 470f)
                quadTo(880f, 625f, 779f, 740f)
                quadTo(678f, 855f, 524f, 871f)
                close()
            }
        }.build()
        return _SlowMotionVideo!!
    }

@Suppress("ObjectPropertyName")
private var _SlowMotionVideo: ImageVector? = null
