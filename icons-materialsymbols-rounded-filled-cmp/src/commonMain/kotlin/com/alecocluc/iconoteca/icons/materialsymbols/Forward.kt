package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Forward: ImageVector
    get() {
        if (_Forward != null) {
            return _Forward!!
        }
        _Forward = ImageVector.Builder(
            name = "Forward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(794f, 436f)
                lineTo(623f, 264f)
                quadTo(614f, 255f, 614f, 242.5f)
                quadTo(614f, 230f, 623f, 221f)
                quadTo(632f, 212f, 644f, 212f)
                quadTo(656f, 212f, 665f, 221f)
                lineTo(859f, 415f)
                quadTo(864f, 420f, 866f, 425f)
                quadTo(868f, 430f, 868f, 436f)
                quadTo(868f, 442f, 866f, 447f)
                quadTo(864f, 452f, 859f, 457f)
                lineTo(666f, 650f)
                quadTo(657f, 659f, 644.5f, 659f)
                quadTo(632f, 659f, 623f, 650f)
                quadTo(614f, 641f, 613.5f, 629f)
                quadTo(613f, 617f, 622f, 608f)
                lineTo(794f, 436f)
                close()
                moveTo(584f, 466f)
                lineTo(279f, 466f)
                quadTo(219f, 466f, 180f, 505f)
                quadTo(141f, 544f, 141f, 604f)
                lineTo(141f, 730f)
                quadTo(141f, 743f, 132.5f, 751.5f)
                quadTo(124f, 760f, 111f, 760f)
                quadTo(98f, 760f, 89.5f, 751.5f)
                quadTo(81f, 743f, 81f, 730f)
                lineTo(81f, 604f)
                quadTo(81f, 519f, 137.5f, 462.5f)
                quadTo(194f, 406f, 279f, 406f)
                lineTo(584f, 406f)
                lineTo(443f, 264f)
                quadTo(434f, 255f, 434f, 242.5f)
                quadTo(434f, 230f, 443f, 221f)
                quadTo(452f, 212f, 464f, 212f)
                quadTo(476f, 212f, 485f, 221f)
                lineTo(679f, 415f)
                quadTo(684f, 420f, 686f, 425f)
                quadTo(688f, 430f, 688f, 436f)
                quadTo(688f, 442f, 686f, 447f)
                quadTo(684f, 452f, 679f, 457f)
                lineTo(486f, 650f)
                quadTo(477f, 659f, 464.5f, 659f)
                quadTo(452f, 659f, 443f, 650f)
                quadTo(434f, 641f, 433.5f, 629f)
                quadTo(433f, 617f, 442f, 608f)
                lineTo(584f, 466f)
                close()
            }
        }.build()
        return _Forward!!
    }

@Suppress("ObjectPropertyName")
private var _Forward: ImageVector? = null
