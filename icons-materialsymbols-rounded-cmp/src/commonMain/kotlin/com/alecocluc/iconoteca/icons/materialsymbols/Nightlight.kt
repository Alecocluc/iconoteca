package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Nightlight: ImageVector
    get() {
        if (_Nightlight != null) {
            return _Nightlight!!
        }
        _Nightlight = ImageVector.Builder(
            name = "Nightlight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(593f, 880f)
                quadTo(505f, 880f, 426.5f, 848.5f)
                quadTo(348f, 817f, 288.63f, 761.94f)
                quadTo(229.26f, 706.87f, 194.63f, 632.44f)
                quadTo(160f, 558f, 160f, 472f)
                quadTo(160f, 386f, 194.5f, 311f)
                quadTo(229f, 236f, 288.5f, 181f)
                quadTo(348f, 126f, 426.5f, 94.5f)
                quadTo(505f, 63f, 593f, 63f)
                quadTo(622.67f, 63f, 652.33f, 68.5f)
                quadTo(682f, 74f, 711f, 84f)
                quadTo(721f, 87f, 726.5f, 95.2f)
                quadTo(732f, 103.41f, 732f, 112f)
                quadTo(732f, 118.12f, 729.5f, 123.56f)
                quadTo(727f, 129f, 722f, 134f)
                quadTo(648f, 200f, 603f, 286.5f)
                quadTo(558f, 373f, 558f, 472f)
                quadTo(558f, 569.92f, 602f, 656.96f)
                quadTo(646f, 744f, 721f, 809f)
                quadTo(726f, 814f, 728.5f, 819.56f)
                quadTo(731f, 825.12f, 731f, 831f)
                quadTo(731f, 839.94f, 726f, 848.47f)
                quadTo(721f, 857f, 711f, 860f)
                quadTo(682f, 870f, 652.48f, 875f)
                quadTo(622.95f, 880f, 593f, 880f)
                close()
                moveTo(593f, 820f)
                lineTo(619.42f, 820f)
                quadTo(632f, 820f, 640f, 819f)
                quadTo(574f, 745f, 536f, 657f)
                quadTo(498f, 569f, 498f, 472f)
                quadTo(498f, 375f, 536f, 287f)
                quadTo(574f, 199f, 640f, 124f)
                quadTo(632f, 123f, 619.42f, 123f)
                lineTo(593f, 123f)
                quadTo(440f, 123f, 330f, 224.96f)
                quadTo(220f, 326.92f, 220f, 471.96f)
                quadTo(220f, 617f, 330f, 718.5f)
                quadTo(440f, 820f, 593f, 820f)
                close()
                moveTo(498f, 471f)
                close()
            }
        }.build()
        return _Nightlight!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlight: ImageVector? = null
