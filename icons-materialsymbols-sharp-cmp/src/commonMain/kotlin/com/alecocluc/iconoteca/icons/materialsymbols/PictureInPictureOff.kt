package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PictureInPictureOff: ImageVector
    get() {
        if (_PictureInPictureOff != null) {
            return _PictureInPictureOff!!
        }
        _PictureInPictureOff = ImageVector.Builder(
            name = "PictureInPictureOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(603f, 517f)
                lineTo(781f, 517f)
                lineTo(781f, 260f)
                lineTo(446f, 260f)
                lineTo(446f, 360f)
                lineTo(506f, 420f)
                lineTo(506f, 320f)
                lineTo(721f, 320f)
                lineTo(721f, 457f)
                lineTo(543f, 457f)
                lineTo(603f, 517f)
                close()
                moveTo(820f, 734f)
                lineTo(820f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 794f)
                lineTo(820f, 734f)
                close()
                moveTo(397f, 483f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
            }
        }.build()
        return _PictureInPictureOff!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureOff: ImageVector? = null
