package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignSpaceEven: ImageVector
    get() {
        if (_AlignSpaceEven != null) {
            return _AlignSpaceEven!!
        }
        _AlignSpaceEven = ImageVector.Builder(
            name = "AlignSpaceEven",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
            }
        }.build()
        return _AlignSpaceEven!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceEven: ImageVector? = null
