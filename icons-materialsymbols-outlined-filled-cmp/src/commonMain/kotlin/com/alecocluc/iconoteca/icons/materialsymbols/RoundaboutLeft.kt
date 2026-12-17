package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RoundaboutLeft: ImageVector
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
                lineTo(610f, 598f)
                quadTo(610f, 575f, 624f, 558f)
                quadTo(638f, 541f, 660f, 538f)
                quadTo(729f, 530f, 774.5f, 479.5f)
                quadTo(820f, 429f, 820f, 360f)
                quadTo(820f, 285f, 767.5f, 232.5f)
                quadTo(715f, 180f, 640f, 180f)
                quadTo(571f, 180f, 520f, 226f)
                quadTo(469f, 272f, 461f, 341f)
                quadTo(459f, 363f, 441.5f, 376.5f)
                quadTo(424f, 390f, 401f, 390f)
                lineTo(194f, 390f)
                lineTo(284f, 480f)
                lineTo(242f, 522f)
                lineTo(80f, 360f)
                lineTo(242f, 198f)
                lineTo(284f, 240f)
                lineTo(194f, 330f)
                lineTo(402f, 330f)
                quadTo(413f, 239f, 481f, 179.5f)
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
