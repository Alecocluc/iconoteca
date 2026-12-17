package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Antigravity: ImageVector
    get() {
        if (_Antigravity != null) {
            return _Antigravity!!
        }
        _Antigravity = ImageVector.Builder(
            name = "Antigravity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(483f, 80f)
                quadTo(564f, 80f, 607f, 140f)
                quadTo(650f, 200f, 682f, 277f)
                quadTo(708f, 342f, 732f, 419.5f)
                quadTo(756f, 497f, 784f, 574f)
                quadTo(810f, 648f, 842.5f, 714.5f)
                quadTo(875f, 781f, 917f, 830f)
                quadTo(925f, 840f, 925f, 851f)
                quadTo(925f, 862f, 917f, 870f)
                quadTo(909f, 878f, 897f, 878.5f)
                quadTo(885f, 879f, 875f, 871f)
                quadTo(793f, 808f, 747f, 729.5f)
                quadTo(701f, 651f, 648f, 593f)
                quadTo(613f, 555f, 572.5f, 532f)
                quadTo(532f, 509f, 483f, 509f)
                quadTo(434f, 509f, 393.5f, 532f)
                quadTo(353f, 555f, 318f, 593f)
                quadTo(265f, 651f, 219f, 729.5f)
                quadTo(173f, 808f, 91f, 871f)
                quadTo(81f, 879f, 69f, 878.5f)
                quadTo(57f, 878f, 49f, 870f)
                quadTo(41f, 862f, 41f, 851f)
                quadTo(41f, 840f, 49f, 830f)
                quadTo(91f, 781f, 123.5f, 714.5f)
                quadTo(156f, 648f, 182f, 574f)
                quadTo(210f, 497f, 234f, 419.5f)
                quadTo(258f, 342f, 284f, 277f)
                quadTo(315f, 200f, 358.5f, 140f)
                quadTo(402f, 80f, 483f, 80f)
                close()
            }
        }.build()
        return _Antigravity!!
    }

@Suppress("ObjectPropertyName")
private var _Antigravity: ImageVector? = null
