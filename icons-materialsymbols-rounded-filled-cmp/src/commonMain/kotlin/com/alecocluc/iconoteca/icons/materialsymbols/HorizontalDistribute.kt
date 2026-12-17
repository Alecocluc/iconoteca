package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HorizontalDistribute: ImageVector
    get() {
        if (_HorizontalDistribute != null) {
            return _HorizontalDistribute!!
        }
        _HorizontalDistribute = ImageVector.Builder(
            name = "HorizontalDistribute",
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
                moveTo(444.5f, 665.42f)
                quadTo(430f, 650.83f, 430f, 630f)
                lineTo(430f, 330f)
                quadTo(430f, 309.17f, 444.62f, 294.58f)
                quadTo(459.24f, 280f, 480.12f, 280f)
                quadTo(501f, 280f, 515.5f, 294.58f)
                quadTo(530f, 309.17f, 530f, 330f)
                lineTo(530f, 630f)
                quadTo(530f, 650.83f, 515.38f, 665.42f)
                quadTo(500.76f, 680f, 479.88f, 680f)
                quadTo(459f, 680f, 444.5f, 665.42f)
                close()
                moveTo(828.5f, 871.37f)
                quadTo(820f, 862.75f, 820f, 850f)
                lineTo(820f, 110f)
                quadTo(820f, 97.25f, 828.68f, 88.62f)
                quadTo(837.35f, 80f, 850.18f, 80f)
                quadTo(863f, 80f, 871.5f, 88.62f)
                quadTo(880f, 97.25f, 880f, 110f)
                lineTo(880f, 850f)
                quadTo(880f, 862.75f, 871.32f, 871.37f)
                quadTo(862.65f, 880f, 849.82f, 880f)
                quadTo(837f, 880f, 828.5f, 871.37f)
                close()
            }
        }.build()
        return _HorizontalDistribute!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalDistribute: ImageVector? = null
