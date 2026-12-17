package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlannerReview: ImageVector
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
                moveTo(492f, 880f)
                lineTo(357f, 254f)
                lineTo(260f, 715f)
                lineTo(80f, 715f)
                lineTo(80f, 656f)
                lineTo(211f, 656f)
                lineTo(323f, 118f)
                lineTo(389f, 118f)
                lineTo(524f, 748f)
                lineTo(611f, 365f)
                lineTo(679f, 365f)
                lineTo(750f, 656f)
                lineTo(880f, 656f)
                lineTo(880f, 715f)
                lineTo(704f, 715f)
                lineTo(646f, 484f)
                lineTo(554f, 880f)
                lineTo(492f, 880f)
                close()
            }
        }.build()
        return _PlannerReview!!
    }

@Suppress("ObjectPropertyName")
private var _PlannerReview: ImageVector? = null
