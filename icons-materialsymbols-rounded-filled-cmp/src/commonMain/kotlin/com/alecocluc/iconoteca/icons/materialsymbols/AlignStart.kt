package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignStart: ImageVector
    get() {
        if (_AlignStart != null) {
            return _AlignStart!!
        }
        _AlignStart = ImageVector.Builder(
            name = "AlignStart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 140f)
                quadTo(97.25f, 140f, 88.63f, 131.32f)
                quadTo(80f, 122.65f, 80f, 109.82f)
                quadTo(80f, 97f, 88.63f, 88.5f)
                quadTo(97.25f, 80f, 110f, 80f)
                lineTo(850f, 80f)
                quadTo(862.75f, 80f, 871.38f, 88.68f)
                quadTo(880f, 97.35f, 880f, 110.18f)
                quadTo(880f, 123f, 871.38f, 131.5f)
                quadTo(862.75f, 140f, 850f, 140f)
                lineTo(110f, 140f)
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
                moveTo(320f, 630f)
                quadTo(307.25f, 630f, 298.63f, 621.37f)
                quadTo(290f, 612.75f, 290f, 600f)
                lineTo(290f, 560f)
                quadTo(290f, 547.25f, 298.63f, 538.62f)
                quadTo(307.25f, 530f, 320f, 530f)
                lineTo(640f, 530f)
                quadTo(652.75f, 530f, 661.38f, 538.62f)
                quadTo(670f, 547.25f, 670f, 560f)
                lineTo(670f, 600f)
                quadTo(670f, 612.75f, 661.38f, 621.37f)
                quadTo(652.75f, 630f, 640f, 630f)
                lineTo(320f, 630f)
                close()
            }
        }.build()
        return _AlignStart!!
    }

@Suppress("ObjectPropertyName")
private var _AlignStart: ImageVector? = null
