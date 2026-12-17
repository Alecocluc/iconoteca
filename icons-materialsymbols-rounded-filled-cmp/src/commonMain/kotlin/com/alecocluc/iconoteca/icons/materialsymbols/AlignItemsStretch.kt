package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignItemsStretch: ImageVector
    get() {
        if (_AlignItemsStretch != null) {
            return _AlignItemsStretch!!
        }
        _AlignItemsStretch = ImageVector.Builder(
            name = "AlignItemsStretch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 710f)
                quadTo(307.25f, 710f, 298.63f, 701.37f)
                quadTo(290f, 692.75f, 290f, 680f)
                lineTo(290f, 280f)
                quadTo(290f, 267.25f, 298.63f, 258.62f)
                quadTo(307.25f, 250f, 320f, 250f)
                lineTo(360f, 250f)
                quadTo(372.75f, 250f, 381.38f, 258.62f)
                quadTo(390f, 267.25f, 390f, 280f)
                lineTo(390f, 680f)
                quadTo(390f, 692.75f, 381.38f, 701.37f)
                quadTo(372.75f, 710f, 360f, 710f)
                lineTo(320f, 710f)
                close()
                moveTo(600f, 710f)
                quadTo(587.25f, 710f, 578.63f, 701.37f)
                quadTo(570f, 692.75f, 570f, 680f)
                lineTo(570f, 280f)
                quadTo(570f, 267.25f, 578.63f, 258.62f)
                quadTo(587.25f, 250f, 600f, 250f)
                lineTo(640f, 250f)
                quadTo(652.75f, 250f, 661.38f, 258.62f)
                quadTo(670f, 267.25f, 670f, 280f)
                lineTo(670f, 680f)
                quadTo(670f, 692.75f, 661.38f, 701.37f)
                quadTo(652.75f, 710f, 640f, 710f)
                lineTo(600f, 710f)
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
        return _AlignItemsStretch!!
    }

@Suppress("ObjectPropertyName")
private var _AlignItemsStretch: ImageVector? = null
