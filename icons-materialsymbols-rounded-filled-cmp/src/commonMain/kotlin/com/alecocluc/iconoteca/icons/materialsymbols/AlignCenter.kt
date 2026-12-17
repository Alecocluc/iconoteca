package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignCenter: ImageVector
    get() {
        if (_AlignCenter != null) {
            return _AlignCenter!!
        }
        _AlignCenter = ImageVector.Builder(
            name = "AlignCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(850f, 450f)
                quadTo(862.75f, 450f, 871.38f, 458.68f)
                quadTo(880f, 467.35f, 880f, 480.18f)
                quadTo(880f, 493f, 871.38f, 501.5f)
                quadTo(862.75f, 510f, 850f, 510f)
                lineTo(110f, 510f)
                close()
                moveTo(320f, 390f)
                quadTo(307.25f, 390f, 298.63f, 381.37f)
                quadTo(290f, 372.75f, 290f, 360f)
                lineTo(290f, 320f)
                quadTo(290f, 307.25f, 298.63f, 298.62f)
                quadTo(307.25f, 290f, 320f, 290f)
                lineTo(640f, 290f)
                quadTo(652.75f, 290f, 661.38f, 298.62f)
                quadTo(670f, 307.25f, 670f, 320f)
                lineTo(670f, 360f)
                quadTo(670f, 372.75f, 661.38f, 381.37f)
                quadTo(652.75f, 390f, 640f, 390f)
                lineTo(320f, 390f)
                close()
                moveTo(320f, 670f)
                quadTo(307.25f, 670f, 298.63f, 661.37f)
                quadTo(290f, 652.75f, 290f, 640f)
                lineTo(290f, 600f)
                quadTo(290f, 587.25f, 298.63f, 578.62f)
                quadTo(307.25f, 570f, 320f, 570f)
                lineTo(640f, 570f)
                quadTo(652.75f, 570f, 661.38f, 578.62f)
                quadTo(670f, 587.25f, 670f, 600f)
                lineTo(670f, 640f)
                quadTo(670f, 652.75f, 661.38f, 661.37f)
                quadTo(652.75f, 670f, 640f, 670f)
                lineTo(320f, 670f)
                close()
            }
        }.build()
        return _AlignCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenter: ImageVector? = null
