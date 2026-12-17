package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ThumbnailBar: ImageVector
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
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(340f, 160f)
                lineTo(340f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(400f, 800f)
                lineTo(400f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(400f, 800f)
                close()
            }
        }.build()
        return _ThumbnailBar!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbnailBar: ImageVector? = null
