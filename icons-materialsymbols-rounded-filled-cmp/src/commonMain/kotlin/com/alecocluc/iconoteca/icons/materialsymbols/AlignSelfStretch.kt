package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignSelfStretch: ImageVector
    get() {
        if (_AlignSelfStretch != null) {
            return _AlignSelfStretch!!
        }
        _AlignSelfStretch = ImageVector.Builder(
            name = "AlignSelfStretch",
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
                moveTo(460f, 690f)
                quadTo(447.25f, 690f, 438.63f, 681.37f)
                quadTo(430f, 672.75f, 430f, 660f)
                lineTo(430f, 280f)
                quadTo(430f, 267.25f, 438.63f, 258.62f)
                quadTo(447.25f, 250f, 460f, 250f)
                lineTo(500f, 250f)
                quadTo(512.75f, 250f, 521.38f, 258.62f)
                quadTo(530f, 267.25f, 530f, 280f)
                lineTo(530f, 660f)
                quadTo(530f, 672.75f, 521.38f, 681.37f)
                quadTo(512.75f, 690f, 500f, 690f)
                lineTo(460f, 690f)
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
        return _AlignSelfStretch!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSelfStretch: ImageVector? = null
