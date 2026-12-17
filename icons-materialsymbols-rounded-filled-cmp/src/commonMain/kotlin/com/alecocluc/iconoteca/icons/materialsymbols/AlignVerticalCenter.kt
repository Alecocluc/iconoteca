package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignVerticalCenter: ImageVector
    get() {
        if (_AlignVerticalCenter != null) {
            return _AlignVerticalCenter!!
        }
        _AlignVerticalCenter = ImageVector.Builder(
            name = "AlignVerticalCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304.5f, 825.42f)
                quadTo(290f, 810.83f, 290f, 790f)
                lineTo(290f, 510f)
                lineTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(290f, 450f)
                lineTo(290f, 170f)
                quadTo(290f, 149.17f, 304.62f, 134.58f)
                quadTo(319.24f, 120f, 340.12f, 120f)
                quadTo(361f, 120f, 375.5f, 134.58f)
                quadTo(390f, 149.17f, 390f, 170f)
                lineTo(390f, 450f)
                lineTo(570f, 450f)
                lineTo(570f, 290f)
                quadTo(570f, 269.17f, 584.62f, 254.58f)
                quadTo(599.24f, 240f, 620.12f, 240f)
                quadTo(641f, 240f, 655.5f, 254.58f)
                quadTo(670f, 269.17f, 670f, 290f)
                lineTo(670f, 450f)
                lineTo(850f, 450f)
                quadTo(862.75f, 450f, 871.38f, 458.68f)
                quadTo(880f, 467.35f, 880f, 480.18f)
                quadTo(880f, 493f, 871.38f, 501.5f)
                quadTo(862.75f, 510f, 850f, 510f)
                lineTo(670f, 510f)
                lineTo(670f, 670f)
                quadTo(670f, 690.83f, 655.38f, 705.42f)
                quadTo(640.76f, 720f, 619.88f, 720f)
                quadTo(599f, 720f, 584.5f, 705.42f)
                quadTo(570f, 690.83f, 570f, 670f)
                lineTo(570f, 510f)
                lineTo(390f, 510f)
                lineTo(390f, 790f)
                quadTo(390f, 810.83f, 375.38f, 825.42f)
                quadTo(360.76f, 840f, 339.88f, 840f)
                quadTo(319f, 840f, 304.5f, 825.42f)
                close()
            }
        }.build()
        return _AlignVerticalCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalCenter: ImageVector? = null
