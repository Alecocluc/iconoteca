package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VerticalDistribute: ImageVector
    get() {
        if (_VerticalDistribute != null) {
            return _VerticalDistribute!!
        }
        _VerticalDistribute = ImageVector.Builder(
            name = "VerticalDistribute",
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
                moveTo(330f, 530f)
                quadTo(309.17f, 530f, 294.58f, 515.38f)
                quadTo(280f, 500.76f, 280f, 479.88f)
                quadTo(280f, 459f, 294.58f, 444.5f)
                quadTo(309.17f, 430f, 330f, 430f)
                lineTo(630f, 430f)
                quadTo(650.83f, 430f, 665.42f, 444.62f)
                quadTo(680f, 459.24f, 680f, 480.12f)
                quadTo(680f, 501f, 665.42f, 515.5f)
                quadTo(650.83f, 530f, 630f, 530f)
                lineTo(330f, 530f)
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
        return _VerticalDistribute!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalDistribute: ImageVector? = null
