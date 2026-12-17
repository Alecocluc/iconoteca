package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PictureInPictureMobile: ImageVector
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
                moveTo(800f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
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
                moveTo(695f, 514f)
                lineTo(695f, 179f)
                lineTo(438f, 179f)
                lineTo(438f, 514f)
                lineTo(695f, 514f)
                close()
                moveTo(635f, 454f)
                lineTo(498f, 454f)
                lineTo(498f, 239f)
                lineTo(635f, 239f)
                lineTo(635f, 454f)
                close()
            }
        }.build()
        return _PictureInPictureMobile!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureMobile: ImageVector? = null
