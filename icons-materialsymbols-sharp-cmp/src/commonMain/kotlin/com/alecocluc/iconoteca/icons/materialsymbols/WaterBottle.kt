package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WaterBottle: ImageVector
    get() {
        if (_WaterBottle != null) {
            return _WaterBottle!!
        }
        _WaterBottle = ImageVector.Builder(
            name = "WaterBottle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(375f, 820f)
                lineTo(625f, 820f)
                lineTo(657f, 475f)
                quadTo(645f, 467f, 636.5f, 455.5f)
                quadTo(628f, 444f, 623f, 430f)
                lineTo(377f, 430f)
                quadTo(372f, 444f, 363.5f, 455.5f)
                quadTo(355f, 467f, 343f, 475f)
                lineTo(375f, 820f)
                close()
                moveTo(366f, 260f)
                lineTo(349f, 329f)
                quadTo(358f, 337f, 365f, 347.5f)
                quadTo(372f, 358f, 376f, 370f)
                lineTo(625f, 370f)
                quadTo(629f, 359f, 635.5f, 348.5f)
                quadTo(642f, 338f, 651f, 330f)
                lineTo(634f, 260f)
                lineTo(366f, 260f)
                close()
                moveTo(320f, 880f)
                lineTo(280f, 440f)
                lineTo(299f, 430f)
                quadTo(307f, 425f, 313f, 418f)
                quadTo(319f, 411f, 319f, 401f)
                quadTo(319f, 392f, 315f, 384f)
                quadTo(311f, 376f, 303f, 372f)
                lineTo(280f, 360f)
                lineTo(320f, 200f)
                lineTo(470f, 200f)
                lineTo(470f, 140f)
                lineTo(410f, 140f)
                lineTo(410f, 80f)
                lineTo(590f, 80f)
                lineTo(590f, 140f)
                lineTo(530f, 140f)
                lineTo(530f, 200f)
                lineTo(680f, 200f)
                lineTo(719f, 358f)
                lineTo(696f, 370f)
                quadTo(688f, 374f, 684f, 382f)
                quadTo(680f, 390f, 680f, 399f)
                quadTo(680f, 409f, 686f, 416.5f)
                quadTo(692f, 424f, 700f, 429f)
                lineTo(719f, 438f)
                lineTo(680f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(500f, 430f)
                close()
                moveTo(500f, 370f)
                close()
            }
        }.build()
        return _WaterBottle!!
    }

@Suppress("ObjectPropertyName")
private var _WaterBottle: ImageVector? = null
