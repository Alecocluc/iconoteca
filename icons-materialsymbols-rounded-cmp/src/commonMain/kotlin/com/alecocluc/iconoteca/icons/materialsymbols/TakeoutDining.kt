package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TakeoutDining: ImageVector
    get() {
        if (_TakeoutDining != null) {
            return _TakeoutDining!!
        }
        _TakeoutDining = ImageVector.Builder(
            name = "TakeoutDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304f, 740f)
                lineTo(656f, 740f)
                lineTo(679f, 430f)
                lineTo(281f, 430f)
                lineTo(304f, 740f)
                close()
                moveTo(277f, 370f)
                lineTo(683f, 370f)
                lineTo(688f, 297f)
                lineTo(568f, 180f)
                lineTo(392f, 180f)
                lineTo(272f, 297f)
                lineTo(277f, 370f)
                close()
                moveTo(220f, 424f)
                lineTo(100f, 298f)
                quadTo(92f, 289f, 92f, 277f)
                quadTo(92f, 265f, 101f, 256f)
                quadTo(110f, 247f, 122.5f, 247f)
                quadTo(135f, 247f, 144f, 256f)
                lineTo(215f, 329f)
                lineTo(213f, 306f)
                quadTo(211f, 292f, 215.5f, 280f)
                quadTo(220f, 268f, 230f, 258f)
                lineTo(348f, 138f)
                quadTo(356f, 130f, 367.5f, 125f)
                quadTo(379f, 120f, 391f, 120f)
                lineTo(569f, 120f)
                quadTo(581f, 120f, 592.5f, 125f)
                quadTo(604f, 130f, 612f, 138f)
                lineTo(730f, 258f)
                quadTo(740f, 268f, 744.5f, 280f)
                quadTo(749f, 292f, 747f, 306f)
                lineTo(745f, 329f)
                lineTo(816f, 256f)
                quadTo(825f, 247f, 837.5f, 247f)
                quadTo(850f, 247f, 859f, 256f)
                quadTo(868f, 265f, 868f, 277f)
                quadTo(868f, 289f, 860f, 298f)
                lineTo(740f, 424f)
                lineTo(220f, 424f)
                close()
                moveTo(656f, 800f)
                lineTo(304f, 800f)
                quadTo(281f, 800f, 263.5f, 783.5f)
                quadTo(246f, 767f, 244f, 744f)
                lineTo(220f, 424f)
                lineTo(740f, 424f)
                lineTo(716f, 744f)
                quadTo(714f, 767f, 696.5f, 783.5f)
                quadTo(679f, 800f, 656f, 800f)
                close()
                moveTo(480f, 370f)
                close()
                moveTo(480f, 430f)
                close()
            }
        }.build()
        return _TakeoutDining!!
    }

@Suppress("ObjectPropertyName")
private var _TakeoutDining: ImageVector? = null
