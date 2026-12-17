package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhotoCameraFront: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(880f, 207f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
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
                moveTo(531.5f, 478.5f)
                quadTo(553f, 457f, 553f, 427f)
                quadTo(553f, 397f, 531.5f, 375.5f)
                quadTo(510f, 354f, 480f, 354f)
                quadTo(450f, 354f, 428.5f, 375.5f)
                quadTo(407f, 397f, 407f, 427f)
                quadTo(407f, 457f, 428.5f, 478.5f)
                quadTo(450f, 500f, 480f, 500f)
                quadTo(510f, 500f, 531.5f, 478.5f)
                close()
            }
        }.build()
        return _PhotoCameraFront!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraFront: ImageVector? = null
