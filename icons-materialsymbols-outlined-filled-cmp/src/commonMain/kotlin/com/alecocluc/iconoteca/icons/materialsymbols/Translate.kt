package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Translate: ImageVector
    get() {
        if (_Translate != null) {
            return _Translate!!
        }
        _Translate = ImageVector.Builder(
            name = "Translate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(475f, 880f)
                lineTo(660f, 400f)
                lineTo(739f, 400f)
                lineTo(924f, 880f)
                lineTo(859f, 880f)
                lineTo(814f, 763f)
                lineTo(584f, 763f)
                lineTo(539f, 880f)
                lineTo(475f, 880f)
                close()
                moveTo(162f, 759f)
                lineTo(120f, 717f)
                lineTo(321f, 516f)
                quadTo(270f, 463f, 235.5f, 408.5f)
                quadTo(201f, 354f, 183f, 300f)
                lineTo(248f, 300f)
                quadTo(264f, 343f, 291.5f, 385f)
                quadTo(319f, 427f, 364f, 473f)
                quadTo(410f, 425f, 449f, 355.5f)
                quadTo(488f, 286f, 505f, 220f)
                lineTo(40f, 220f)
                lineTo(40f, 160f)
                lineTo(330f, 160f)
                lineTo(330f, 80f)
                lineTo(390f, 80f)
                lineTo(390f, 160f)
                lineTo(680f, 160f)
                lineTo(680f, 220f)
                lineTo(567f, 220f)
                quadTo(550f, 298f, 505.5f, 379.5f)
                quadTo(461f, 461f, 406f, 517f)
                lineTo(508f, 621f)
                lineTo(484f, 684f)
                lineTo(363f, 559f)
                lineTo(162f, 759f)
                close()
                moveTo(605f, 708f)
                lineTo(793f, 708f)
                lineTo(699f, 460f)
                lineTo(605f, 708f)
                close()
            }
        }.build()
        return _Translate!!
    }

@Suppress("ObjectPropertyName")
private var _Translate: ImageVector? = null
