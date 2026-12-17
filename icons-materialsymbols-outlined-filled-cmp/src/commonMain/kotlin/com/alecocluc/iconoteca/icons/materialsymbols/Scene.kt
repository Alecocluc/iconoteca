package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Scene: ImageVector
    get() {
        if (_Scene != null) {
            return _Scene!!
        }
        _Scene = ImageVector.Builder(
            name = "Scene",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 880f)
                lineTo(820f, 270f)
                quadTo(820f, 232f, 794f, 206f)
                quadTo(768f, 180f, 730f, 180f)
                lineTo(680f, 180f)
                lineTo(680f, 242f)
                quadTo(680f, 249.71f, 674.86f, 254.86f)
                quadTo(669.71f, 260f, 662f, 260f)
                lineTo(438f, 260f)
                quadTo(428f, 260f, 423.5f, 249f)
                quadTo(419f, 238f, 423f, 230f)
                lineTo(499f, 66f)
                quadTo(504f, 54f, 515.4f, 47f)
                quadTo(526.8f, 40f, 542f, 40f)
                lineTo(634f, 40f)
                quadTo(653.71f, 40f, 666.86f, 55f)
                quadTo(680f, 70f, 680f, 90f)
                lineTo(680f, 120f)
                lineTo(730f, 120f)
                quadTo(793f, 120f, 836.5f, 163.5f)
                quadTo(880f, 207f, 880f, 270f)
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                close()
                moveTo(190f, 880f)
                quadTo(143.25f, 880f, 111.63f, 848.37f)
                quadTo(80f, 816.75f, 80f, 770f)
                lineTo(80f, 672f)
                quadTo(80f, 647f, 97.5f, 629.5f)
                quadTo(115f, 612f, 140f, 612f)
                quadTo(165f, 612f, 182.5f, 629.5f)
                quadTo(200f, 647f, 200f, 672f)
                lineTo(200f, 760f)
                lineTo(580f, 760f)
                lineTo(580f, 670f)
                quadTo(580f, 645f, 597.5f, 627.5f)
                quadTo(615f, 610f, 640f, 610f)
                quadTo(665f, 610f, 682.5f, 627.5f)
                quadTo(700f, 645f, 700f, 670f)
                lineTo(700f, 770f)
                quadTo(700f, 816.75f, 668.38f, 848.37f)
                quadTo(636.75f, 880f, 590f, 880f)
                lineTo(190f, 880f)
                close()
                moveTo(230f, 730f)
                lineTo(230f, 670f)
                quadTo(230f, 638f, 214f, 614f)
                quadTo(198f, 590f, 160f, 582f)
                lineTo(160f, 480f)
                quadTo(160f, 455.25f, 177.63f, 437.62f)
                quadTo(195.25f, 420f, 220f, 420f)
                lineTo(560f, 420f)
                quadTo(584.75f, 420f, 602.38f, 437.62f)
                quadTo(620f, 455.25f, 620f, 480f)
                lineTo(620f, 582f)
                quadTo(582f, 590f, 566f, 614f)
                quadTo(550f, 638f, 550f, 670f)
                lineTo(550f, 730f)
                lineTo(230f, 730f)
                close()
            }
        }.build()
        return _Scene!!
    }

@Suppress("ObjectPropertyName")
private var _Scene: ImageVector? = null
