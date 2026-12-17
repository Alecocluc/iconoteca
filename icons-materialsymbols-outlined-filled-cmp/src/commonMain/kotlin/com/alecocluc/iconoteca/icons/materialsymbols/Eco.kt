package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Eco: ImageVector
    get() {
        if (_Eco != null) {
            return _Eco!!
        }
        _Eco = ImageVector.Builder(
            name = "Eco",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(444f, 880f)
                quadTo(402f, 880f, 365.5f, 872f)
                quadTo(329f, 864f, 298f, 848f)
                quadTo(330f, 729f, 385.5f, 617.5f)
                quadTo(441f, 506f, 535f, 431f)
                quadTo(423f, 485f, 340.5f, 581f)
                quadTo(258f, 677f, 228f, 799f)
                quadTo(224f, 795f, 220.5f, 792f)
                quadTo(217f, 789f, 213f, 785f)
                quadTo(168f, 740f, 144f, 682f)
                quadTo(120f, 624f, 120f, 560f)
                quadTo(120f, 491f, 146f, 427f)
                quadTo(172f, 363f, 221f, 314f)
                quadTo(298f, 235f, 421f, 211.5f)
                quadTo(544f, 188f, 789f, 205f)
                quadTo(808f, 443f, 783.5f, 570f)
                quadTo(759f, 697f, 679f, 777f)
                quadTo(631f, 827f, 570f, 853.5f)
                quadTo(509f, 880f, 444f, 880f)
                close()
            }
        }.build()
        return _Eco!!
    }

@Suppress("ObjectPropertyName")
private var _Eco: ImageVector? = null
