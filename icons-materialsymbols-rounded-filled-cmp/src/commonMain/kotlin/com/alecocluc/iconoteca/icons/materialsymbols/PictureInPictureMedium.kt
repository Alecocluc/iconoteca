package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PictureInPictureMedium: ImageVector
    get() {
        if (_PictureInPictureMedium != null) {
            return _PictureInPictureMedium!!
        }
        _PictureInPictureMedium = ImageVector.Builder(
            name = "PictureInPictureMedium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(335f, 640f)
                quadTo(322.25f, 640f, 313.63f, 631.37f)
                quadTo(305f, 622.75f, 305f, 610f)
                lineTo(305f, 333f)
                quadTo(305f, 320.25f, 313.63f, 311.62f)
                quadTo(322.25f, 303f, 335f, 303f)
                lineTo(690f, 303f)
                quadTo(702.75f, 303f, 711.38f, 311.62f)
                quadTo(720f, 320.25f, 720f, 333f)
                lineTo(720f, 610f)
                quadTo(720f, 622.75f, 711.38f, 631.37f)
                quadTo(702.75f, 640f, 690f, 640f)
                lineTo(335f, 640f)
                close()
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
            }
        }.build()
        return _PictureInPictureMedium!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureMedium: ImageVector? = null
