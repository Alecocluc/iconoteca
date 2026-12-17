package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignHorizontalCenter: ImageVector
    get() {
        if (_AlignHorizontalCenter != null) {
            return _AlignHorizontalCenter!!
        }
        _AlignHorizontalCenter = ImageVector.Builder(
            name = "AlignHorizontalCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 850f)
                lineTo(450f, 670f)
                lineTo(290f, 670f)
                quadTo(269.17f, 670f, 254.58f, 655.38f)
                quadTo(240f, 640.76f, 240f, 619.88f)
                quadTo(240f, 599f, 254.58f, 584.5f)
                quadTo(269.17f, 570f, 290f, 570f)
                lineTo(450f, 570f)
                lineTo(450f, 390f)
                lineTo(170f, 390f)
                quadTo(149.17f, 390f, 134.58f, 375.38f)
                quadTo(120f, 360.76f, 120f, 339.88f)
                quadTo(120f, 319f, 134.58f, 304.5f)
                quadTo(149.17f, 290f, 170f, 290f)
                lineTo(450f, 290f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.68f, 88.62f)
                quadTo(467.35f, 80f, 480.18f, 80f)
                quadTo(493f, 80f, 501.5f, 88.62f)
                quadTo(510f, 97.25f, 510f, 110f)
                lineTo(510f, 290f)
                lineTo(790f, 290f)
                quadTo(810.83f, 290f, 825.42f, 304.62f)
                quadTo(840f, 319.24f, 840f, 340.12f)
                quadTo(840f, 361f, 825.42f, 375.5f)
                quadTo(810.83f, 390f, 790f, 390f)
                lineTo(510f, 390f)
                lineTo(510f, 570f)
                lineTo(670f, 570f)
                quadTo(690.83f, 570f, 705.42f, 584.62f)
                quadTo(720f, 599.24f, 720f, 620.12f)
                quadTo(720f, 641f, 705.42f, 655.5f)
                quadTo(690.83f, 670f, 670f, 670f)
                lineTo(510f, 670f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                close()
            }
        }.build()
        return _AlignHorizontalCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalCenter: ImageVector? = null
