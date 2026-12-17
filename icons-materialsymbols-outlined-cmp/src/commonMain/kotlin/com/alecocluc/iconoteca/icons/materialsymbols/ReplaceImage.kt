package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ReplaceImage: ImageVector
    get() {
        if (_ReplaceImage != null) {
            return _ReplaceImage!!
        }
        _ReplaceImage = ImageVector.Builder(
            name = "ReplaceImage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(347f, 770f)
                lineTo(613f, 770f)
                lineTo(527f, 657f)
                lineTo(461f, 735f)
                lineTo(417f, 676f)
                lineTo(347f, 770f)
                close()
                moveTo(300f, 880f)
                quadTo(275.25f, 880f, 257.63f, 862.37f)
                quadTo(240f, 844.75f, 240f, 820f)
                lineTo(240f, 460f)
                quadTo(240f, 435.25f, 257.63f, 417.62f)
                quadTo(275.25f, 400f, 300f, 400f)
                lineTo(660f, 400f)
                quadTo(684.75f, 400f, 702.38f, 417.62f)
                quadTo(720f, 435.25f, 720f, 460f)
                lineTo(720f, 820f)
                quadTo(720f, 844.75f, 702.38f, 862.37f)
                quadTo(684.75f, 880f, 660f, 880f)
                lineTo(300f, 880f)
                close()
                moveTo(300f, 820f)
                lineTo(660f, 820f)
                lineTo(660f, 460f)
                lineTo(300f, 460f)
                lineTo(300f, 820f)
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
                moveTo(300f, 820f)
                lineTo(300f, 460f)
                lineTo(300f, 820f)
                close()
            }
        }.build()
        return _ReplaceImage!!
    }

@Suppress("ObjectPropertyName")
private var _ReplaceImage: ImageVector? = null
