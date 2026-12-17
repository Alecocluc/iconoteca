package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignJustifyCenter: ImageVector
    get() {
        if (_AlignJustifyCenter != null) {
            return _AlignJustifyCenter!!
        }
        _AlignJustifyCenter = ImageVector.Builder(
            name = "AlignJustifyCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.68f, 88.62f)
                quadTo(467.35f, 80f, 480.18f, 80f)
                quadTo(493f, 80f, 501.5f, 88.62f)
                quadTo(510f, 97.25f, 510f, 110f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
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
        return _AlignJustifyCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifyCenter: ImageVector? = null
