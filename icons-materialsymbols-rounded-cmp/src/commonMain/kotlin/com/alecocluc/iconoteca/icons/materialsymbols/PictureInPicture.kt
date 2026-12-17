package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PictureInPicture: ImageVector
    get() {
        if (_PictureInPicture != null) {
            return _PictureInPicture!!
        }
        _PictureInPicture = ImageVector.Builder(
            name = "PictureInPicture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(476f, 517f)
                lineTo(751f, 517f)
                quadTo(763.75f, 517f, 772.38f, 508.37f)
                quadTo(781f, 499.75f, 781f, 487f)
                lineTo(781f, 290f)
                quadTo(781f, 277.25f, 772.38f, 268.62f)
                quadTo(763.75f, 260f, 751f, 260f)
                lineTo(476f, 260f)
                quadTo(463.25f, 260f, 454.63f, 268.62f)
                quadTo(446f, 277.25f, 446f, 290f)
                lineTo(446f, 487f)
                quadTo(446f, 499.75f, 454.63f, 508.37f)
                quadTo(463.25f, 517f, 476f, 517f)
                close()
                moveTo(506f, 457f)
                lineTo(506f, 320f)
                lineTo(721f, 320f)
                lineTo(721f, 457f)
                lineTo(506f, 457f)
                close()
            }
        }.build()
        return _PictureInPicture!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPicture: ImageVector? = null
