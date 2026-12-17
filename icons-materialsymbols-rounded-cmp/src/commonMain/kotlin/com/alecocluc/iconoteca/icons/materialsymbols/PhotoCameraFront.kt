package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PhotoCameraFront: ImageVector
    get() {
        if (_PhotoCameraFront != null) {
            return _PhotoCameraFront!!
        }
        _PhotoCameraFront = ImageVector.Builder(
            name = "PhotoCameraFront",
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
                moveTo(320f, 674f)
                lineTo(640f, 674f)
                lineTo(640f, 655f)
                quadTo(640f, 613f, 597.5f, 590f)
                quadTo(555f, 567f, 480f, 567f)
                quadTo(405f, 567f, 362.5f, 590f)
                quadTo(320f, 613f, 320f, 655f)
                lineTo(320f, 674f)
                close()
                moveTo(531.5f, 478.58f)
                quadTo(553f, 457.16f, 553f, 427.08f)
                quadTo(553f, 397f, 531.58f, 375.5f)
                quadTo(510.16f, 354f, 480.08f, 354f)
                quadTo(450f, 354f, 428.5f, 375.42f)
                quadTo(407f, 396.84f, 407f, 426.92f)
                quadTo(407f, 457f, 428.42f, 478.5f)
                quadTo(449.84f, 500f, 479.92f, 500f)
                quadTo(510f, 500f, 531.5f, 478.58f)
                close()
            }
        }.build()
        return _PhotoCameraFront!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraFront: ImageVector? = null
