package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NoFlash: ImageVector
    get() {
        if (_NoFlash != null) {
            return _NoFlash!!
        }
        _NoFlash = ImageVector.Builder(
            name = "NoFlash",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(720f, 806f)
                lineTo(720f, 880f)
                lineTo(80f, 880f)
                lineTo(80f, 376f)
                lineTo(250f, 376f)
                lineTo(269f, 355f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(394f, 480f)
                quadTo(330f, 483f, 285f, 529f)
                quadTo(240f, 575f, 240f, 640f)
                quadTo(240f, 706f, 287f, 753f)
                quadTo(334f, 800f, 400f, 800f)
                quadTo(465f, 800f, 511.5f, 755.5f)
                quadTo(558f, 711f, 561f, 647f)
                lineTo(394f, 480f)
                close()
                moveTo(400f, 740f)
                quadTo(358f, 740f, 329f, 711f)
                quadTo(300f, 682f, 300f, 640f)
                quadTo(300f, 598f, 329f, 569f)
                quadTo(358f, 540f, 400f, 540f)
                quadTo(442f, 540f, 471f, 569f)
                quadTo(500f, 598f, 500f, 640f)
                quadTo(500f, 682f, 471f, 711f)
                quadTo(442f, 740f, 400f, 740f)
                close()
                moveTo(720f, 634f)
                lineTo(406f, 320f)
                lineTo(499f, 320f)
                lineTo(550f, 376f)
                lineTo(720f, 376f)
                lineTo(720f, 634f)
                close()
                moveTo(774f, 414f)
                lineTo(774f, 250f)
                lineTo(744f, 250f)
                lineTo(744f, 80f)
                lineTo(880f, 80f)
                lineTo(821f, 214f)
                lineTo(880f, 214f)
                lineTo(774f, 414f)
                close()
            }
        }.build()
        return _NoFlash!!
    }

@Suppress("ObjectPropertyName")
private var _NoFlash: ImageVector? = null
