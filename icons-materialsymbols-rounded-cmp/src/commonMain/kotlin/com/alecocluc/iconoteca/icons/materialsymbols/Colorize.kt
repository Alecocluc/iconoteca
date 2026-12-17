package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Colorize: ImageVector
    get() {
        if (_Colorize != null) {
            return _Colorize!!
        }
        _Colorize = ImageVector.Builder(
            name = "Colorize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 810f)
                lineTo(120f, 697f)
                quadTo(120f, 685f, 125f, 673.5f)
                quadTo(130f, 662f, 138f, 654f)
                lineTo(497f, 295f)
                lineTo(425f, 223f)
                lineTo(466f, 182f)
                lineTo(558f, 274f)
                lineTo(700f, 132f)
                quadTo(705f, 127f, 711f, 124f)
                quadTo(717f, 121f, 723f, 121f)
                quadTo(729f, 121f, 735f, 124f)
                quadTo(741f, 127f, 747f, 132f)
                lineTo(828f, 213f)
                quadTo(833f, 219f, 836f, 225f)
                quadTo(839f, 231f, 839f, 237f)
                quadTo(839f, 243f, 836f, 249f)
                quadTo(833f, 255f, 828f, 260f)
                lineTo(686f, 402f)
                lineTo(778f, 494f)
                lineTo(737f, 535f)
                lineTo(665f, 463f)
                lineTo(306f, 822f)
                quadTo(298f, 830f, 286.5f, 835f)
                quadTo(275f, 840f, 263f, 840f)
                lineTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                close()
                moveTo(180f, 780f)
                lineTo(267f, 780f)
                lineTo(622f, 425f)
                lineTo(535f, 338f)
                lineTo(180f, 693f)
                lineTo(180f, 780f)
                close()
                moveTo(643f, 360f)
                lineTo(767f, 236f)
                lineTo(724f, 193f)
                lineTo(600f, 317f)
                lineTo(643f, 360f)
                close()
                moveTo(643f, 360f)
                lineTo(600f, 317f)
                lineTo(643f, 360f)
                close()
            }
        }.build()
        return _Colorize!!
    }

@Suppress("ObjectPropertyName")
private var _Colorize: ImageVector? = null
