package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Sync: ImageVector
    get() {
        if (_Sync != null) {
            return _Sync!!
        }
        _Sync = ImageVector.Builder(
            name = "Sync",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167f, 800f)
                lineTo(167f, 740f)
                lineTo(297f, 740f)
                lineTo(282f, 728f)
                quadTo(218f, 677f, 189f, 617f)
                quadTo(160f, 557f, 160f, 483f)
                quadTo(160f, 377f, 222.5f, 292.5f)
                quadTo(285f, 208f, 387f, 176f)
                lineTo(387f, 238f)
                quadTo(312f, 267f, 266f, 334.5f)
                quadTo(220f, 402f, 220f, 483f)
                quadTo(220f, 546f, 243.5f, 592.5f)
                quadTo(267f, 639f, 307f, 673f)
                lineTo(337f, 694f)
                lineTo(337f, 570f)
                lineTo(397f, 570f)
                lineTo(397f, 800f)
                lineTo(167f, 800f)
                close()
                moveTo(574f, 785f)
                lineTo(574f, 722f)
                quadTo(650f, 693f, 695f, 625.5f)
                quadTo(740f, 558f, 740f, 477f)
                quadTo(740f, 429f, 716.5f, 379.5f)
                quadTo(693f, 330f, 655f, 292f)
                lineTo(626f, 266f)
                lineTo(626f, 390f)
                lineTo(565f, 390f)
                lineTo(565f, 160f)
                lineTo(795f, 160f)
                lineTo(795f, 220f)
                lineTo(665f, 220f)
                lineTo(680f, 234f)
                quadTo(740f, 290f, 770f, 354f)
                quadTo(800f, 418f, 800f, 477f)
                quadTo(800f, 583f, 738f, 668f)
                quadTo(676f, 753f, 574f, 785f)
                close()
            }
        }.build()
        return _Sync!!
    }

@Suppress("ObjectPropertyName")
private var _Sync: ImageVector? = null
