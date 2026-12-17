package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignEnd: ImageVector
    get() {
        if (_AlignEnd != null) {
            return _AlignEnd!!
        }
        _AlignEnd = ImageVector.Builder(
            name = "AlignEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 880f)
                quadTo(97.25f, 880f, 88.63f, 871.32f)
                quadTo(80f, 862.65f, 80f, 849.82f)
                quadTo(80f, 837f, 88.63f, 828.5f)
                quadTo(97.25f, 820f, 110f, 820f)
                lineTo(850f, 820f)
                quadTo(862.75f, 820f, 871.38f, 828.68f)
                quadTo(880f, 837.35f, 880f, 850.18f)
                quadTo(880f, 863f, 871.38f, 871.5f)
                quadTo(862.75f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                close()
                moveTo(320f, 430f)
                quadTo(307.25f, 430f, 298.63f, 421.37f)
                quadTo(290f, 412.75f, 290f, 400f)
                lineTo(290f, 360f)
                quadTo(290f, 347.25f, 298.63f, 338.62f)
                quadTo(307.25f, 330f, 320f, 330f)
                lineTo(640f, 330f)
                quadTo(652.75f, 330f, 661.38f, 338.62f)
                quadTo(670f, 347.25f, 670f, 360f)
                lineTo(670f, 400f)
                quadTo(670f, 412.75f, 661.38f, 421.37f)
                quadTo(652.75f, 430f, 640f, 430f)
                lineTo(320f, 430f)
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
        return _AlignEnd!!
    }

@Suppress("ObjectPropertyName")
private var _AlignEnd: ImageVector? = null
