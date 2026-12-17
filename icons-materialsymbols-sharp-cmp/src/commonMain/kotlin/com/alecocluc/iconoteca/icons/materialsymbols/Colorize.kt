package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Colorize: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 672f)
                lineTo(497f, 295f)
                lineTo(425f, 223f)
                lineTo(466f, 182f)
                lineTo(558f, 274f)
                lineTo(724f, 108f)
                lineTo(852f, 236f)
                lineTo(686f, 402f)
                lineTo(778f, 494f)
                lineTo(737f, 535f)
                lineTo(665f, 463f)
                lineTo(288f, 840f)
                lineTo(120f, 840f)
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
