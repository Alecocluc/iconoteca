package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PictureInPictureOff: ImageVector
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
                moveTo(543f, 457f)
                lineTo(603f, 517f)
                lineTo(736f, 517f)
                quadTo(754.75f, 517f, 767.88f, 503.87f)
                quadTo(781f, 490.75f, 781f, 472f)
                lineTo(781f, 305f)
                quadTo(781f, 286.25f, 767.88f, 273.12f)
                quadTo(754.75f, 260f, 736f, 260f)
                lineTo(491f, 260f)
                quadTo(472f, 260f, 459f, 273f)
                quadTo(446f, 286f, 446f, 305f)
                lineTo(446f, 320f)
                lineTo(721f, 320f)
                lineTo(721f, 457f)
                lineTo(543f, 457f)
                close()
                moveTo(865f, 779f)
                lineTo(820f, 734f)
                lineTo(820f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740.16f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(397f, 483f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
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
