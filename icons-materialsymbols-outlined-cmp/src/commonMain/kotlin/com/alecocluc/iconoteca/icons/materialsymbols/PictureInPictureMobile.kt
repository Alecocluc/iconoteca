package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PictureInPictureMobile: ImageVector
    get() {
        if (_PictureInPictureMobile != null) {
            return _PictureInPictureMobile!!
        }
        _PictureInPictureMobile = ImageVector.Builder(
            name = "PictureInPictureMobile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
                moveTo(438f, 514f)
                lineTo(695f, 514f)
                lineTo(695f, 179f)
                lineTo(438f, 179f)
                lineTo(438f, 514f)
                close()
                moveTo(498f, 454f)
                lineTo(498f, 239f)
                lineTo(635f, 239f)
                lineTo(635f, 454f)
                lineTo(498f, 454f)
                close()
            }
        }.build()
        return _PictureInPictureMobile!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureMobile: ImageVector? = null
