package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VideoFile: ImageVector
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
                lineTo(642f, 676f)
                lineTo(642f, 524f)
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
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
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
