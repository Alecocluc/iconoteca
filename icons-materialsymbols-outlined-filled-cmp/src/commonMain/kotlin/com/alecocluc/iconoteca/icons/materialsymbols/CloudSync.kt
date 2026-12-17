package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CloudSync: ImageVector
    get() {
        if (_CloudSync != null) {
            return _CloudSync!!
        }
        _CloudSync = ImageVector.Builder(
            name = "CloudSync",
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
                quadTo(233f, 692f, 196.5f, 631.5f)
                quadTo(160f, 571f, 160f, 483f)
                quadTo(160f, 383f, 219f, 296.5f)
                quadTo(278f, 210f, 387f, 176f)
                lineTo(387f, 238f)
                quadTo(316f, 264f, 268f, 331f)
                quadTo(220f, 398f, 220f, 483f)
                quadTo(220f, 547f, 247.5f, 600.5f)
                quadTo(275f, 654f, 337f, 694f)
                lineTo(337f, 570f)
                lineTo(397f, 570f)
                lineTo(397f, 800f)
                lineTo(167f, 800f)
                close()
                moveTo(600f, 800f)
                quadTo(550f, 800f, 515f, 765f)
                quadTo(480f, 730f, 480f, 680f)
                quadTo(480f, 632f, 513f, 597f)
                quadTo(546f, 562f, 594f, 560f)
                quadTo(611f, 524f, 644.5f, 502f)
                quadTo(678f, 480f, 720f, 480f)
                quadTo(773f, 480f, 811.5f, 514.5f)
                quadTo(850f, 549f, 858f, 600f)
                lineTo(860f, 600f)
                quadTo(902f, 600f, 931f, 630f)
                quadTo(960f, 660f, 960f, 699f)
                quadTo(960f, 741f, 931f, 770.5f)
                quadTo(902f, 800f, 860f, 800f)
                lineTo(600f, 800f)
                close()
                moveTo(736f, 440f)
                quadTo(725f, 389f, 698f, 346.5f)
                quadTo(671f, 304f, 626f, 266f)
                lineTo(626f, 390f)
                lineTo(566f, 390f)
                lineTo(566f, 160f)
                lineTo(796f, 160f)
                lineTo(796f, 220f)
                lineTo(665f, 220f)
                quadTo(714f, 261f, 751.5f, 320.5f)
                quadTo(789f, 380f, 797f, 440f)
                lineTo(736f, 440f)
                close()
            }
        }.build()
        return _CloudSync!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSync: ImageVector? = null
