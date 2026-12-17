package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StylusLaserPointer: ImageVector
    get() {
        if (_StylusLaserPointer != null) {
            return _StylusLaserPointer!!
        }
        _StylusLaserPointer = ImageVector.Builder(
            name = "StylusLaserPointer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 848f)
                quadTo(250f, 816f, 250f, 770f)
                quadTo(250f, 724f, 282f, 692f)
                quadTo(314f, 660f, 360f, 660f)
                quadTo(406f, 660f, 438f, 692f)
                quadTo(470f, 724f, 470f, 770f)
                quadTo(470f, 816f, 438f, 848f)
                quadTo(406f, 880f, 360f, 880f)
                quadTo(314f, 880f, 282f, 848f)
                close()
                moveTo(529f, 748f)
                quadTo(523f, 702f, 495.5f, 666.5f)
                quadTo(468f, 631f, 427f, 614f)
                lineTo(559f, 480f)
                lineTo(226f, 480f)
                quadTo(197f, 480f, 178.5f, 457f)
                quadTo(160f, 434f, 160f, 404f)
                quadTo(160f, 386f, 169f, 371f)
                quadTo(178f, 356f, 193f, 347f)
                lineTo(691f, 47f)
                quadTo(705f, 38f, 721.5f, 42.5f)
                quadTo(738f, 47f, 746f, 61f)
                quadTo(754f, 75f, 750.5f, 91.5f)
                quadTo(747f, 108f, 733f, 116f)
                lineTo(314f, 370f)
                lineTo(734f, 370f)
                quadTo(761f, 370f, 780.5f, 389.5f)
                quadTo(800f, 409f, 800f, 436f)
                quadTo(800f, 453f, 796f, 468.5f)
                quadTo(792f, 484f, 781f, 495f)
                lineTo(529f, 748f)
                close()
            }
        }.build()
        return _StylusLaserPointer!!
    }

@Suppress("ObjectPropertyName")
private var _StylusLaserPointer: ImageVector? = null
