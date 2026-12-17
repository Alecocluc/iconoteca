package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ThumbnailBar: ImageVector
    get() {
        if (_ThumbnailBar != null) {
            return _ThumbnailBar!!
        }
        _ThumbnailBar = ImageVector.Builder(
            name = "ThumbnailBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(400f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(400f, 220f)
                lineTo(400f, 740f)
                close()
                moveTo(340f, 740f)
                lineTo(340f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(340f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(340f, 740f)
                lineTo(400f, 740f)
                lineTo(340f, 740f)
                close()
                moveTo(340f, 220f)
                lineTo(400f, 220f)
                lineTo(340f, 220f)
                close()
            }
        }.build()
        return _ThumbnailBar!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbnailBar: ImageVector? = null
