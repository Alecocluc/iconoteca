package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PhotoCameraBack: ImageVector
    get() {
        if (_PhotoCameraBack != null) {
            return _PhotoCameraBack!!
        }
        _PhotoCameraBack = ImageVector.Builder(
            name = "PhotoCameraBack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(342f, 141f)
                quadTo(350f, 130f, 362f, 125f)
                quadTo(374f, 120f, 388f, 120f)
                lineTo(572f, 120f)
                quadTo(586f, 120f, 598f, 125f)
                quadTo(610f, 130f, 618f, 141f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(843f, 207f, 861.5f, 225.5f)
                quadTo(880f, 244f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
                moveTo(283f, 700f)
                lineTo(683f, 700f)
                quadTo(692f, 700f, 696.5f, 692f)
                quadTo(701f, 684f, 695f, 676f)
                lineTo(583f, 529f)
                quadTo(578f, 523f, 571f, 523f)
                quadTo(564f, 523f, 559f, 529f)
                lineTo(445f, 680f)
                lineTo(365f, 581f)
                quadTo(360f, 575f, 353f, 575f)
                quadTo(346f, 575f, 341f, 581f)
                lineTo(271f, 676f)
                quadTo(266f, 684f, 270.25f, 692f)
                quadTo(274.5f, 700f, 283f, 700f)
                close()
            }
        }.build()
        return _PhotoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraBack: ImageVector? = null
