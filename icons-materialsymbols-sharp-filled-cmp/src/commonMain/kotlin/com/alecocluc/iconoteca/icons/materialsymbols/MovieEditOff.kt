package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MovieEditOff: ImageVector
    get() {
        if (_MovieEditOff != null) {
            return _MovieEditOff!!
        }
        _MovieEditOff = ImageVector.Builder(
            name = "MovieEditOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(823f, 616f)
                lineTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(785f, 578f)
                lineTo(823f, 616f)
                close()
                moveTo(804f, 718f)
                lineTo(682f, 596f)
                lineTo(823f, 455f)
                lineTo(945f, 577f)
                lineTo(804f, 718f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(596f, 596f)
                lineTo(500f, 692f)
                lineTo(500f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(640f, 554f)
                lineTo(246f, 160f)
                lineTo(324f, 160f)
                lineTo(398f, 312f)
                lineTo(528f, 312f)
                lineTo(454f, 160f)
                lineTo(584f, 160f)
                lineTo(658f, 312f)
                lineTo(788f, 312f)
                lineTo(714f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 315f)
                lineTo(640f, 554f)
                close()
                moveTo(886f, 886f)
                lineTo(843f, 929f)
                lineTo(718f, 804f)
                lineTo(683f, 840f)
                lineTo(560f, 840f)
                lineTo(560f, 717f)
                lineTo(596f, 682f)
                lineTo(31f, 117f)
                lineTo(74f, 74f)
                lineTo(886f, 886f)
                close()
            }
        }.build()
        return _MovieEditOff!!
    }

@Suppress("ObjectPropertyName")
private var _MovieEditOff: ImageVector? = null
