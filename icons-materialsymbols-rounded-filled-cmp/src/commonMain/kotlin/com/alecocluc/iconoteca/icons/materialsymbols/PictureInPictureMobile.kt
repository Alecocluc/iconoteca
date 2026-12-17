package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PictureInPictureMobile: ImageVector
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
                moveTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                close()
                moveTo(695f, 484f)
                lineTo(695f, 209f)
                quadTo(695f, 196f, 686.5f, 187.5f)
                quadTo(678f, 179f, 665f, 179f)
                lineTo(468f, 179f)
                quadTo(455f, 179f, 446.5f, 187.5f)
                quadTo(438f, 196f, 438f, 209f)
                lineTo(438f, 484f)
                quadTo(438f, 497f, 446.5f, 505.5f)
                quadTo(455f, 514f, 468f, 514f)
                lineTo(665f, 514f)
                quadTo(678f, 514f, 686.5f, 505.5f)
                quadTo(695f, 497f, 695f, 484f)
                close()
            }
        }.build()
        return _PictureInPictureMobile!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureMobile: ImageVector? = null
