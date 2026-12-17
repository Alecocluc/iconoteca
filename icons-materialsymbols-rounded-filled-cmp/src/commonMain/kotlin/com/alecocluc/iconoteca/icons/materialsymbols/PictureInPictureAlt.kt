package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PictureInPictureAlt: ImageVector
    get() {
        if (_PictureInPictureAlt != null) {
            return _PictureInPictureAlt!!
        }
        _PictureInPictureAlt = ImageVector.Builder(
            name = "PictureInPictureAlt",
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
                moveTo(476f, 695f)
                lineTo(751f, 695f)
                quadTo(764f, 695f, 772.5f, 686.5f)
                quadTo(781f, 678f, 781f, 665f)
                lineTo(781f, 468f)
                quadTo(781f, 455f, 772.5f, 446.5f)
                quadTo(764f, 438f, 751f, 438f)
                lineTo(476f, 438f)
                quadTo(463f, 438f, 454.5f, 446.5f)
                quadTo(446f, 455f, 446f, 468f)
                lineTo(446f, 665f)
                quadTo(446f, 678f, 454.5f, 686.5f)
                quadTo(463f, 695f, 476f, 695f)
                close()
                moveTo(614f, 566f)
                close()
            }
        }.build()
        return _PictureInPictureAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureAlt: ImageVector? = null
