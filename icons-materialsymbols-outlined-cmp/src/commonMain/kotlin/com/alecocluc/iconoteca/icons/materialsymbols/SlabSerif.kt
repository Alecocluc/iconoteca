package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SlabSerif: ImageVector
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
                moveTo(230f, 720f)
                lineTo(426f, 720f)
                lineTo(426f, 660f)
                lineTo(341f, 660f)
                lineTo(377f, 565f)
                lineTo(576f, 565f)
                lineTo(613f, 660f)
                lineTo(529f, 660f)
                lineTo(529f, 720f)
                lineTo(730f, 720f)
                lineTo(730f, 660f)
                lineTo(688.81f, 660f)
                lineTo(522f, 240f)
                lineTo(438f, 240f)
                lineTo(272f, 660f)
                lineTo(230f, 660f)
                lineTo(230f, 720f)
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
