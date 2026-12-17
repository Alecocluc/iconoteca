package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignJustifyFlexEnd: ImageVector
    get() {
        if (_AlignJustifyFlexEnd != null) {
            return _AlignJustifyFlexEnd!!
        }
        _AlignJustifyFlexEnd = ImageVector.Builder(
            name = "AlignJustifyFlexEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(828.5f, 871.37f)
                quadTo(820f, 862.75f, 820f, 850f)
                lineTo(820f, 110f)
                quadTo(820f, 97.25f, 828.68f, 88.62f)
                quadTo(837.35f, 80f, 850.18f, 80f)
                quadTo(863f, 80f, 871.5f, 88.62f)
                quadTo(880f, 97.25f, 880f, 110f)
                lineTo(880f, 850f)
                quadTo(880f, 862.75f, 871.32f, 871.37f)
                quadTo(862.65f, 880f, 849.82f, 880f)
                quadTo(837f, 880f, 828.5f, 871.37f)
                close()
                moveTo(600f, 670f)
                quadTo(587.25f, 670f, 578.63f, 661.37f)
                quadTo(570f, 652.75f, 570f, 640f)
                lineTo(570f, 320f)
                quadTo(570f, 307.25f, 578.63f, 298.62f)
                quadTo(587.25f, 290f, 600f, 290f)
                lineTo(640f, 290f)
                quadTo(652.75f, 290f, 661.38f, 298.62f)
                quadTo(670f, 307.25f, 670f, 320f)
                lineTo(670f, 640f)
                quadTo(670f, 652.75f, 661.38f, 661.37f)
                quadTo(652.75f, 670f, 640f, 670f)
                lineTo(600f, 670f)
                close()
                moveTo(360f, 670f)
                quadTo(347.25f, 670f, 338.63f, 661.37f)
                quadTo(330f, 652.75f, 330f, 640f)
                lineTo(330f, 320f)
                quadTo(330f, 307.25f, 338.63f, 298.62f)
                quadTo(347.25f, 290f, 360f, 290f)
                lineTo(400f, 290f)
                quadTo(412.75f, 290f, 421.38f, 298.62f)
                quadTo(430f, 307.25f, 430f, 320f)
                lineTo(430f, 640f)
                quadTo(430f, 652.75f, 421.38f, 661.37f)
                quadTo(412.75f, 670f, 400f, 670f)
                lineTo(360f, 670f)
                close()
            }
        }.build()
        return _AlignJustifyFlexEnd!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifyFlexEnd: ImageVector? = null
