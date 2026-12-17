package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ReplaceVideo: ImageVector
    get() {
        if (_ReplaceVideo != null) {
            return _ReplaceVideo!!
        }
        _ReplaceVideo = ImageVector.Builder(
            name = "ReplaceVideo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 460f)
                lineTo(260f, 460f)
                lineTo(260f, 820f)
                close()
                moveTo(131f, 340f)
                quadTo(163f, 222f, 260.5f, 151f)
                quadTo(358f, 80f, 480f, 80f)
                quadTo(571f, 80f, 650.5f, 122.5f)
                quadTo(730f, 165f, 780f, 241f)
                lineTo(780f, 110f)
                lineTo(840f, 110f)
                lineTo(840f, 340f)
                lineTo(610f, 340f)
                lineTo(610f, 280f)
                lineTo(734f, 280f)
                quadTo(692f, 214f, 625f, 177f)
                quadTo(558f, 140f, 480f, 140f)
                quadTo(383f, 140f, 304f, 194.5f)
                quadTo(225f, 249f, 193f, 340f)
                lineTo(131f, 340f)
                close()
                moveTo(260f, 820f)
                lineTo(260f, 460f)
                lineTo(260f, 820f)
                close()
                moveTo(260f, 880f)
                quadTo(235.25f, 880f, 217.63f, 862.37f)
                quadTo(200f, 844.75f, 200f, 820f)
                lineTo(200f, 460f)
                quadTo(200f, 435.25f, 217.63f, 417.62f)
                quadTo(235.25f, 400f, 260f, 400f)
                lineTo(620f, 400f)
                quadTo(644.75f, 400f, 662.38f, 417.62f)
                quadTo(680f, 435.25f, 680f, 460f)
                lineTo(680f, 600f)
                lineTo(800f, 480f)
                lineTo(800f, 800f)
                lineTo(680f, 680f)
                lineTo(680f, 820f)
                quadTo(680f, 844.75f, 662.38f, 862.37f)
                quadTo(644.75f, 880f, 620f, 880f)
                lineTo(260f, 880f)
                close()
            }
        }.build()
        return _ReplaceVideo!!
    }

@Suppress("ObjectPropertyName")
private var _ReplaceVideo: ImageVector? = null
