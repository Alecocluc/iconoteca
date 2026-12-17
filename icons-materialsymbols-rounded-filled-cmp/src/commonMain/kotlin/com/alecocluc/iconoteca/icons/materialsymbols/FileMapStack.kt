package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FileMapStack: ImageVector
    get() {
        if (_FileMapStack != null) {
            return _FileMapStack!!
        }
        _FileMapStack = ImageVector.Builder(
            name = "FileMapStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(509f, 407f)
                quadTo(496f, 394f, 496f, 376f)
                quadTo(496f, 358f, 509f, 345f)
                quadTo(522f, 332f, 540f, 332f)
                quadTo(558f, 332f, 571f, 345f)
                quadTo(584f, 358f, 584f, 376f)
                quadTo(584f, 394f, 571f, 407f)
                quadTo(558f, 420f, 540f, 420f)
                quadTo(522f, 420f, 509f, 407f)
                close()
                moveTo(540f, 640f)
                quadTo(629f, 565f, 672.5f, 500f)
                quadTo(716f, 435f, 716f, 380f)
                quadTo(716f, 297f, 662.5f, 248.5f)
                quadTo(609f, 200f, 540f, 200f)
                quadTo(471f, 200f, 417.5f, 248.5f)
                quadTo(364f, 297f, 364f, 380f)
                quadTo(364f, 435f, 407.5f, 500f)
                quadTo(451f, 565f, 540f, 640f)
                close()
            }
        }.build()
        return _FileMapStack!!
    }

@Suppress("ObjectPropertyName")
private var _FileMapStack: ImageVector? = null
