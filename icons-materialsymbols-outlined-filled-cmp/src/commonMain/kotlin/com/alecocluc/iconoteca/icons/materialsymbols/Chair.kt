package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Chair: ImageVector
    get() {
        if (_Chair != null) {
            return _Chair!!
        }
        _Chair = ImageVector.Builder(
            name = "Chair",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(193f, 841f)
                quadTo(180f, 841f, 171.5f, 832.5f)
                quadTo(163f, 824f, 163f, 811f)
                lineTo(163f, 768f)
                lineTo(144f, 768f)
                quadTo(99f, 768f, 69.5f, 735.5f)
                quadTo(40f, 703f, 40f, 658f)
                lineTo(40f, 416f)
                quadTo(40f, 385f, 60.5f, 362.5f)
                quadTo(81f, 340f, 111f, 340f)
                quadTo(141f, 340f, 161.5f, 362.5f)
                quadTo(182f, 385f, 182f, 416f)
                lineTo(182f, 589f)
                lineTo(778f, 589f)
                lineTo(778f, 416f)
                quadTo(778f, 385f, 798.5f, 362.5f)
                quadTo(819f, 340f, 849f, 340f)
                quadTo(879f, 340f, 899.5f, 362.5f)
                quadTo(920f, 385f, 920f, 416f)
                lineTo(920f, 658f)
                quadTo(920f, 703f, 890.5f, 735.5f)
                quadTo(861f, 768f, 817f, 768f)
                lineTo(797f, 768f)
                lineTo(797f, 811f)
                quadTo(797f, 824f, 788.5f, 832.5f)
                quadTo(780f, 841f, 767f, 841f)
                quadTo(754f, 841f, 745.5f, 832.5f)
                quadTo(737f, 824f, 737f, 811f)
                lineTo(737f, 768f)
                lineTo(223f, 768f)
                lineTo(223f, 811f)
                quadTo(223f, 824f, 214.5f, 832.5f)
                quadTo(206f, 841f, 193f, 841f)
                close()
                moveTo(242f, 529f)
                lineTo(242f, 416f)
                quadTo(242f, 368f, 215.5f, 330.5f)
                quadTo(189f, 293f, 144f, 283f)
                lineTo(144f, 223f)
                quadTo(144f, 181f, 172f, 150.5f)
                quadTo(200f, 120f, 242f, 120f)
                lineTo(718f, 120f)
                quadTo(760f, 120f, 788.5f, 150.5f)
                quadTo(817f, 181f, 817f, 223f)
                lineTo(817f, 283f)
                quadTo(772f, 294f, 745f, 331.5f)
                quadTo(718f, 369f, 718f, 416f)
                lineTo(718f, 529f)
                lineTo(242f, 529f)
                close()
            }
        }.build()
        return _Chair!!
    }

@Suppress("ObjectPropertyName")
private var _Chair: ImageVector? = null
