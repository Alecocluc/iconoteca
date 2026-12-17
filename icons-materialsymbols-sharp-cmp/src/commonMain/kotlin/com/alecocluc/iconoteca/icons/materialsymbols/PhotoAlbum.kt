package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhotoAlbum: ImageVector
    get() {
        if (_PhotoAlbum != null) {
            return _PhotoAlbum!!
        }
        _PhotoAlbum = ImageVector.Builder(
            name = "PhotoAlbum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(680f, 140f)
                lineTo(680f, 406f)
                lineTo(583f, 350f)
                lineTo(486f, 406f)
                lineTo(486f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(284f, 723f)
                lineTo(681f, 723f)
                lineTo(553f, 552f)
                lineTo(448f, 688f)
                lineTo(378f, 600f)
                lineTo(284f, 723f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(486f, 406f)
                lineTo(583f, 350f)
                lineTo(680f, 406f)
                lineTo(583f, 350f)
                lineTo(486f, 406f)
                close()
            }
        }.build()
        return _PhotoAlbum!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoAlbum: ImageVector? = null
