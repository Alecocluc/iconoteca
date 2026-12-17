package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignVerticalTop: ImageVector
    get() {
        if (_AlignVerticalTop != null) {
            return _AlignVerticalTop!!
        }
        _AlignVerticalTop = ImageVector.Builder(
            name = "AlignVerticalTop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304.5f, 865.42f)
                quadTo(290f, 850.83f, 290f, 830f)
                lineTo(290f, 290f)
                quadTo(290f, 269.17f, 304.62f, 254.58f)
                quadTo(319.24f, 240f, 340.12f, 240f)
                quadTo(361f, 240f, 375.5f, 254.58f)
                quadTo(390f, 269.17f, 390f, 290f)
                lineTo(390f, 830f)
                quadTo(390f, 850.83f, 375.38f, 865.42f)
                quadTo(360.76f, 880f, 339.88f, 880f)
                quadTo(319f, 880f, 304.5f, 865.42f)
                close()
                moveTo(584.5f, 625.42f)
                quadTo(570f, 610.83f, 570f, 590f)
                lineTo(570f, 290f)
                quadTo(570f, 269.17f, 584.62f, 254.58f)
                quadTo(599.24f, 240f, 620.12f, 240f)
                quadTo(641f, 240f, 655.5f, 254.58f)
                quadTo(670f, 269.17f, 670f, 290f)
                lineTo(670f, 590f)
                quadTo(670f, 610.83f, 655.38f, 625.42f)
                quadTo(640.76f, 640f, 619.88f, 640f)
                quadTo(599f, 640f, 584.5f, 625.42f)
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
        return _AlignVerticalTop!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalTop: ImageVector? = null
