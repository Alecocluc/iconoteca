package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FileMapStack: ImageVector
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
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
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
                quadTo(629f, 565f, 672.5f, 500.21f)
                quadTo(716f, 435.43f, 716f, 380.06f)
                quadTo(716f, 297f, 662.72f, 248.5f)
                quadTo(609.43f, 200f, 540.22f, 200f)
                quadTo(471f, 200f, 417.5f, 248.5f)
                quadTo(364f, 297f, 364f, 380.06f)
                quadTo(364f, 435.43f, 407.5f, 500.21f)
                quadTo(451f, 565f, 540f, 640f)
                close()
            }
        }.build()
        return _FileMapStack!!
    }

@Suppress("ObjectPropertyName")
private var _FileMapStack: ImageVector? = null
