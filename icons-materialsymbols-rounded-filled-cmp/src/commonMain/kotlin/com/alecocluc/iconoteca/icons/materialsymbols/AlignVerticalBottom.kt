package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignVerticalBottom: ImageVector
    get() {
        if (_AlignVerticalBottom != null) {
            return _AlignVerticalBottom!!
        }
        _AlignVerticalBottom = ImageVector.Builder(
            name = "AlignVerticalBottom",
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
                moveTo(304.5f, 705.42f)
                quadTo(290f, 690.83f, 290f, 670f)
                lineTo(290f, 130f)
                quadTo(290f, 109.17f, 304.62f, 94.58f)
                quadTo(319.24f, 80f, 340.12f, 80f)
                quadTo(361f, 80f, 375.5f, 94.58f)
                quadTo(390f, 109.17f, 390f, 130f)
                lineTo(390f, 670f)
                quadTo(390f, 690.83f, 375.38f, 705.42f)
                quadTo(360.76f, 720f, 339.88f, 720f)
                quadTo(319f, 720f, 304.5f, 705.42f)
                close()
                moveTo(584.5f, 705.42f)
                quadTo(570f, 690.83f, 570f, 670f)
                lineTo(570f, 370f)
                quadTo(570f, 349.17f, 584.62f, 334.58f)
                quadTo(599.24f, 320f, 620.12f, 320f)
                quadTo(641f, 320f, 655.5f, 334.58f)
                quadTo(670f, 349.17f, 670f, 370f)
                lineTo(670f, 670f)
                quadTo(670f, 690.83f, 655.38f, 705.42f)
                quadTo(640.76f, 720f, 619.88f, 720f)
                quadTo(599f, 720f, 584.5f, 705.42f)
                close()
            }
        }.build()
        return _AlignVerticalBottom!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalBottom: ImageVector? = null
