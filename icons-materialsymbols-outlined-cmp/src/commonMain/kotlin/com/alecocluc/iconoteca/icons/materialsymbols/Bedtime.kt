package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Bedtime: ImageVector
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
                quadTo(80f, 330f, 173f, 218.5f)
                quadTo(266f, 107f, 410f, 80f)
                quadTo(392f, 178f, 421f, 272.63f)
                quadTo(450f, 367.27f, 521f, 438.37f)
                quadTo(592f, 509.47f, 686.5f, 538.51f)
                quadTo(781f, 567.55f, 880f, 549.53f)
                quadTo(854f, 693.73f, 742f, 786.87f)
                quadTo(630f, 880f, 484f, 880f)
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
