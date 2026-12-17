package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PlannerReview: ImageVector
    get() {
        if (_PlannerReview != null) {
            return _PlannerReview!!
        }
        _PlannerReview = ImageVector.Builder(
            name = "PlannerReview",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211f, 656f)
                lineTo(318f, 144f)
                quadTo(320f, 133f, 329f, 125.5f)
                quadTo(338f, 118f, 349f, 118f)
                lineTo(363f, 118f)
                quadTo(374f, 118f, 383f, 125.5f)
                quadTo(392f, 133f, 394f, 144f)
                lineTo(524f, 748f)
                lineTo(605f, 391f)
                quadTo(607f, 380f, 616.5f, 372.5f)
                quadTo(626f, 365f, 637f, 365f)
                lineTo(653f, 365f)
                quadTo(664f, 365f, 673f, 372f)
                quadTo(682f, 379f, 685f, 390f)
                lineTo(750f, 656f)
                lineTo(851f, 656f)
                quadTo(863f, 656f, 871.5f, 664.5f)
                quadTo(880f, 673f, 880f, 685f)
                quadTo(880f, 697f, 871.5f, 706f)
                quadTo(863f, 715f, 851f, 715f)
                lineTo(727f, 715f)
                quadTo(716f, 715f, 708f, 708.5f)
                quadTo(700f, 702f, 698f, 692f)
                lineTo(646f, 484f)
                lineTo(559f, 857f)
                quadTo(557f, 868f, 549f, 874f)
                quadTo(541f, 880f, 530f, 880f)
                lineTo(516f, 880f)
                quadTo(505f, 880f, 497f, 873.5f)
                quadTo(489f, 867f, 487f, 856f)
                lineTo(357f, 254f)
                lineTo(265f, 691f)
                quadTo(263f, 702f, 255f, 708.5f)
                quadTo(247f, 715f, 236f, 715f)
                lineTo(109f, 715f)
                quadTo(97f, 715f, 88.5f, 706f)
                quadTo(80f, 697f, 80f, 685f)
                quadTo(80f, 673f, 89f, 664.5f)
                quadTo(98f, 656f, 110f, 656f)
                lineTo(211f, 656f)
                close()
            }
        }.build()
        return _PlannerReview!!
    }

@Suppress("ObjectPropertyName")
private var _PlannerReview: ImageVector? = null
