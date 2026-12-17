package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Nightlight: ImageVector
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
                moveTo(560f, 880f)
                quadTo(477f, 880f, 404f, 848.5f)
                quadTo(331f, 817f, 277f, 763f)
                quadTo(223f, 709f, 191.5f, 636f)
                quadTo(160f, 563f, 160f, 480f)
                quadTo(160f, 397f, 191.5f, 324f)
                quadTo(223f, 251f, 277f, 197f)
                quadTo(331f, 143f, 404f, 111.5f)
                quadTo(477f, 80f, 560f, 80f)
                quadTo(600f, 80f, 638f, 89.5f)
                quadTo(676f, 99f, 713f, 114f)
                quadTo(722f, 118f, 726.5f, 126f)
                quadTo(731f, 134f, 731f, 142f)
                quadTo(731f, 149f, 728.5f, 154.5f)
                quadTo(726f, 160f, 720f, 165f)
                quadTo(646f, 222f, 603f, 304f)
                quadTo(560f, 386f, 560f, 480f)
                quadTo(560f, 574f, 601.5f, 656f)
                quadTo(643f, 738f, 718f, 795f)
                quadTo(724f, 800f, 727f, 805.5f)
                quadTo(730f, 811f, 730f, 818f)
                quadTo(730f, 826f, 725.5f, 834f)
                quadTo(721f, 842f, 712f, 846f)
                quadTo(676f, 861f, 637.5f, 870.5f)
                quadTo(599f, 880f, 560f, 880f)
                close()
            }
        }.build()
        return _Nightlight!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlight: ImageVector? = null
