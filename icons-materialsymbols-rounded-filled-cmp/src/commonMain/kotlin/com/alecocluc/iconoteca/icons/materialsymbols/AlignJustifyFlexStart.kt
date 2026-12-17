package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignJustifyFlexStart: ImageVector
    get() {
        if (_AlignJustifyFlexStart != null) {
            return _AlignJustifyFlexStart!!
        }
        _AlignJustifyFlexStart = ImageVector.Builder(
            name = "AlignJustifyFlexStart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(109.82f, 880f)
                quadTo(97f, 880f, 88.5f, 871.37f)
                quadTo(80f, 862.75f, 80f, 850f)
                lineTo(80f, 110f)
                quadTo(80f, 97.25f, 88.68f, 88.62f)
                quadTo(97.35f, 80f, 110.18f, 80f)
                quadTo(123f, 80f, 131.5f, 88.62f)
                quadTo(140f, 97.25f, 140f, 110f)
                lineTo(140f, 850f)
                quadTo(140f, 862.75f, 131.32f, 871.37f)
                quadTo(122.65f, 880f, 109.82f, 880f)
                close()
                moveTo(560f, 670f)
                quadTo(547.25f, 670f, 538.63f, 661.37f)
                quadTo(530f, 652.75f, 530f, 640f)
                lineTo(530f, 320f)
                quadTo(530f, 307.25f, 538.63f, 298.62f)
                quadTo(547.25f, 290f, 560f, 290f)
                lineTo(600f, 290f)
                quadTo(612.75f, 290f, 621.38f, 298.62f)
                quadTo(630f, 307.25f, 630f, 320f)
                lineTo(630f, 640f)
                quadTo(630f, 652.75f, 621.38f, 661.37f)
                quadTo(612.75f, 670f, 600f, 670f)
                lineTo(560f, 670f)
                close()
                moveTo(320f, 670f)
                quadTo(307.25f, 670f, 298.63f, 661.37f)
                quadTo(290f, 652.75f, 290f, 640f)
                lineTo(290f, 320f)
                quadTo(290f, 307.25f, 298.63f, 298.62f)
                quadTo(307.25f, 290f, 320f, 290f)
                lineTo(360f, 290f)
                quadTo(372.75f, 290f, 381.38f, 298.62f)
                quadTo(390f, 307.25f, 390f, 320f)
                lineTo(390f, 640f)
                quadTo(390f, 652.75f, 381.38f, 661.37f)
                quadTo(372.75f, 670f, 360f, 670f)
                lineTo(320f, 670f)
                close()
            }
        }.build()
        return _AlignJustifyFlexStart!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifyFlexStart: ImageVector? = null
