package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RoundaboutLeft: ImageVector
    get() {
        if (_RoundaboutLeft != null) {
            return _RoundaboutLeft!!
        }
        _RoundaboutLeft = ImageVector.Builder(
            name = "RoundaboutLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(610f, 840f)
                lineTo(610f, 538f)
                lineTo(660f, 538f)
                quadTo(729f, 538f, 774.5f, 485f)
                quadTo(820f, 432f, 820f, 360f)
                quadTo(820f, 285f, 767.5f, 232.5f)
                quadTo(715f, 180f, 640f, 180f)
                quadTo(568f, 180f, 514.5f, 226f)
                quadTo(461f, 272f, 461f, 341f)
                lineTo(461f, 390f)
                lineTo(194f, 390f)
                lineTo(284f, 480f)
                lineTo(242f, 522f)
                lineTo(80f, 360f)
                lineTo(242f, 198f)
                lineTo(284f, 240f)
                lineTo(194f, 330f)
                lineTo(403f, 330f)
                quadTo(417f, 240f, 483f, 180f)
                quadTo(549f, 120f, 640f, 120f)
                quadTo(740f, 120f, 810f, 190f)
                quadTo(880f, 260f, 880f, 360f)
                quadTo(880f, 451f, 820.5f, 519f)
                quadTo(761f, 587f, 670f, 598f)
                lineTo(670f, 840f)
                lineTo(610f, 840f)
                close()
            }
        }.build()
        return _RoundaboutLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RoundaboutLeft: ImageVector? = null
