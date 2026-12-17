package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PictureInPictureSmall: ImageVector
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
                moveTo(110f, 800f)
                quadTo(97.25f, 800f, 88.63f, 791.32f)
                quadTo(80f, 782.65f, 80f, 769.82f)
                quadTo(80f, 757f, 88.63f, 748.5f)
                quadTo(97.25f, 740f, 110f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 190f)
                quadTo(820f, 177.25f, 828.68f, 168.62f)
                quadTo(837.35f, 160f, 850.18f, 160f)
                quadTo(863f, 160f, 871.5f, 168.62f)
                quadTo(880f, 177.25f, 880f, 190f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(110f, 800f)
                close()
                moveTo(415f, 640f)
                quadTo(402.25f, 640f, 393.63f, 631.37f)
                quadTo(385f, 622.75f, 385f, 610f)
                lineTo(385f, 413f)
                quadTo(385f, 400.25f, 393.63f, 391.62f)
                quadTo(402.25f, 383f, 415f, 383f)
                lineTo(690f, 383f)
                quadTo(702.75f, 383f, 711.38f, 391.62f)
                quadTo(720f, 400.25f, 720f, 413f)
                lineTo(720f, 610f)
                quadTo(720f, 622.75f, 711.38f, 631.37f)
                quadTo(702.75f, 640f, 690f, 640f)
                lineTo(415f, 640f)
                close()
            }
        }.build()
        return _PictureInPictureSmall!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureSmall: ImageVector? = null
