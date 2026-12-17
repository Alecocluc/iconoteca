package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignHorizontalLeft: ImageVector
    get() {
        if (_AlignHorizontalLeft != null) {
            return _AlignHorizontalLeft!!
        }
        _AlignHorizontalLeft = ImageVector.Builder(
            name = "AlignHorizontalLeft",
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
                moveTo(290f, 670f)
                quadTo(269.17f, 670f, 254.58f, 655.38f)
                quadTo(240f, 640.76f, 240f, 619.88f)
                quadTo(240f, 599f, 254.58f, 584.5f)
                quadTo(269.17f, 570f, 290f, 570f)
                lineTo(590f, 570f)
                quadTo(610.83f, 570f, 625.42f, 584.62f)
                quadTo(640f, 599.24f, 640f, 620.12f)
                quadTo(640f, 641f, 625.42f, 655.5f)
                quadTo(610.83f, 670f, 590f, 670f)
                lineTo(290f, 670f)
                close()
                moveTo(290f, 390f)
                quadTo(269.17f, 390f, 254.58f, 375.38f)
                quadTo(240f, 360.76f, 240f, 339.88f)
                quadTo(240f, 319f, 254.58f, 304.5f)
                quadTo(269.17f, 290f, 290f, 290f)
                lineTo(830f, 290f)
                quadTo(850.83f, 290f, 865.42f, 304.62f)
                quadTo(880f, 319.24f, 880f, 340.12f)
                quadTo(880f, 361f, 865.42f, 375.5f)
                quadTo(850.83f, 390f, 830f, 390f)
                lineTo(290f, 390f)
                close()
            }
        }.build()
        return _AlignHorizontalLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalLeft: ImageVector? = null
