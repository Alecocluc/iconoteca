package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PictureInPictureSmall: ImageVector
    get() {
        if (_PictureInPictureSmall != null) {
            return _PictureInPictureSmall!!
        }
        _PictureInPictureSmall = ImageVector.Builder(
            name = "PictureInPictureSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(385f, 640f)
                lineTo(385f, 383f)
                lineTo(720f, 383f)
                lineTo(720f, 640f)
                lineTo(385f, 640f)
                close()
            }
        }.build()
        return _PictureInPictureSmall!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureSmall: ImageVector? = null
