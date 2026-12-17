package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.VideoFile: ImageVector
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
                moveTo(317f, 720f)
                lineTo(562f, 720f)
                lineTo(562f, 630f)
                lineTo(642f, 676f)
                lineTo(642f, 524f)
                lineTo(562f, 570f)
                lineTo(562f, 480f)
                lineTo(317f, 480f)
                lineTo(317f, 720f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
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
