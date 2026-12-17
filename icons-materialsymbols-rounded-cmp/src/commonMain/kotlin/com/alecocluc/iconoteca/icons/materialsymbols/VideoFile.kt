package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VideoFile: ImageVector
    get() {
        if (_VideoFile != null) {
            return _VideoFile!!
        }
        _VideoFile = ImageVector.Builder(
            name = "VideoFile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 720f)
                lineTo(527f, 720f)
                quadTo(541f, 720f, 551.5f, 709.5f)
                quadTo(562f, 699f, 562f, 685f)
                lineTo(562f, 630f)
                lineTo(620f, 663f)
                quadTo(627.59f, 668f, 634.79f, 663.5f)
                quadTo(642f, 659f, 642f, 650f)
                lineTo(642f, 550f)
                quadTo(642f, 541.39f, 635f, 536.7f)
                quadTo(628f, 532f, 620f, 537f)
                lineTo(562f, 570f)
                lineTo(562f, 515f)
                quadTo(562f, 501f, 551.5f, 490.5f)
                quadTo(541f, 480f, 527f, 480f)
                lineTo(352f, 480f)
                quadTo(338f, 480f, 327.5f, 490.5f)
                quadTo(317f, 501f, 317f, 515f)
                lineTo(317f, 685f)
                quadTo(317f, 699f, 327.5f, 709.5f)
                quadTo(338f, 720f, 352f, 720f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568.44f, 80f, 579.72f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.28f)
                quadTo(800f, 311.56f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(581f, 326f)
                quadTo(568.25f, 326f, 559.63f, 317.37f)
                quadTo(551f, 308.75f, 551f, 296f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _VideoFile!!
    }

@Suppress("ObjectPropertyName")
private var _VideoFile: ImageVector? = null
