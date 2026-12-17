package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Bedtime: ImageVector
    get() {
        if (_Bedtime != null) {
            return _Bedtime!!
        }
        _Bedtime = ImageVector.Builder(
            name = "Bedtime",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(484f, 880f)
                quadTo(400f, 880f, 326.5f, 848f)
                quadTo(253f, 816f, 198.5f, 761.5f)
                quadTo(144f, 707f, 112f, 633.5f)
                quadTo(80f, 560f, 80f, 476f)
                quadTo(80f, 344f, 157.5f, 238f)
                quadTo(235f, 132f, 361f, 92f)
                quadTo(378f, 87f, 392f, 97f)
                quadTo(406f, 107f, 404f, 124f)
                quadTo(397f, 212f, 427.5f, 293.5f)
                quadTo(458f, 375f, 521f, 438f)
                quadTo(584f, 501f, 666f, 532f)
                quadTo(748f, 563f, 836f, 556f)
                quadTo(853f, 554f, 862.5f, 569f)
                quadTo(872f, 584f, 867f, 601f)
                quadTo(827f, 726f, 721.5f, 803f)
                quadTo(616f, 880f, 484f, 880f)
                close()
                moveTo(484f, 820f)
                quadTo(584f, 820f, 666f, 763f)
                quadTo(748f, 706f, 798f, 618f)
                quadTo(708f, 610f, 625f, 576.5f)
                quadTo(542f, 543f, 478.5f, 480f)
                quadTo(415f, 417f, 382f, 334.5f)
                quadTo(349f, 252f, 341f, 163f)
                quadTo(253f, 211f, 196.5f, 293.5f)
                quadTo(140f, 376f, 140f, 476f)
                quadTo(140f, 619.33f, 240.33f, 719.67f)
                quadTo(340.67f, 820f, 484f, 820f)
                close()
                moveTo(478f, 480f)
                close()
            }
        }.build()
        return _Bedtime!!
    }

@Suppress("ObjectPropertyName")
private var _Bedtime: ImageVector? = null
