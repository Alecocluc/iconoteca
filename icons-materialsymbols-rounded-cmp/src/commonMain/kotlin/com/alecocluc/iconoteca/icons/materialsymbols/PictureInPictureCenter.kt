package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PictureInPictureCenter: ImageVector
    get() {
        if (_PictureInPictureCenter != null) {
            return _PictureInPictureCenter!!
        }
        _PictureInPictureCenter = ImageVector.Builder(
            name = "PictureInPictureCenter",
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
                moveTo(342f, 609f)
                lineTo(617f, 609f)
                quadTo(629.75f, 609f, 638.38f, 600.37f)
                quadTo(647f, 591.75f, 647f, 579f)
                lineTo(647f, 382f)
                quadTo(647f, 369.25f, 638.38f, 360.62f)
                quadTo(629.75f, 352f, 617f, 352f)
                lineTo(342f, 352f)
                quadTo(329.25f, 352f, 320.63f, 360.62f)
                quadTo(312f, 369.25f, 312f, 382f)
                lineTo(312f, 579f)
                quadTo(312f, 591.75f, 320.63f, 600.37f)
                quadTo(329.25f, 609f, 342f, 609f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _PictureInPictureCenter!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureCenter: ImageVector? = null
