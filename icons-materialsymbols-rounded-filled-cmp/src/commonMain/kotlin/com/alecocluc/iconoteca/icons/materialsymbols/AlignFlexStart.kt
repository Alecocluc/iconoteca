package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignFlexStart: ImageVector
    get() {
        if (_AlignFlexStart != null) {
            return _AlignFlexStart!!
        }
        _AlignFlexStart = ImageVector.Builder(
            name = "AlignFlexStart",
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
                moveTo(460f, 820f)
                quadTo(447.25f, 820f, 438.63f, 811.37f)
                quadTo(430f, 802.75f, 430f, 790f)
                lineTo(430f, 280f)
                quadTo(430f, 267.25f, 438.63f, 258.62f)
                quadTo(447.25f, 250f, 460f, 250f)
                lineTo(500f, 250f)
                quadTo(512.75f, 250f, 521.38f, 258.62f)
                quadTo(530f, 267.25f, 530f, 280f)
                lineTo(530f, 790f)
                quadTo(530f, 802.75f, 521.38f, 811.37f)
                quadTo(512.75f, 820f, 500f, 820f)
                lineTo(460f, 820f)
                close()
            }
        }.build()
        return _AlignFlexStart!!
    }

@Suppress("ObjectPropertyName")
private var _AlignFlexStart: ImageVector? = null
