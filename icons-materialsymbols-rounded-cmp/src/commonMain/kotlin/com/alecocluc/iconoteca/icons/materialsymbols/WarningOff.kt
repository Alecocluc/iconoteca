package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WarningOff: ImageVector
    get() {
        if (_WarningOff != null) {
            return _WarningOff!!
        }
        _WarningOff = ImageVector.Builder(
            name = "WarningOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(462.5f, 714.5f)
                quadTo(454f, 706f, 454f, 693f)
                quadTo(454f, 680f, 462.5f, 671.5f)
                quadTo(471f, 663f, 484f, 663f)
                quadTo(497f, 663f, 505.5f, 671.5f)
                quadTo(514f, 680f, 514f, 693f)
                quadTo(514f, 706f, 505.5f, 714.5f)
                quadTo(497f, 723f, 484f, 723f)
                quadTo(471f, 723f, 462.5f, 714.5f)
                close()
                moveTo(454f, 582f)
                lineTo(454f, 454f)
                lineTo(514f, 514f)
                lineTo(514f, 582f)
                quadTo(514f, 595f, 505.5f, 603.5f)
                quadTo(497f, 612f, 484f, 612f)
                quadTo(471f, 612f, 462.5f, 603.5f)
                quadTo(454f, 595f, 454f, 582f)
                close()
                moveTo(494.5f, 113.5f)
                quadTo(501f, 117f, 506f, 125f)
                lineTo(799f, 632f)
                quadTo(807f, 645f, 802.5f, 656f)
                quadTo(798f, 667f, 788f, 672f)
                quadTo(778f, 677f, 766.5f, 676f)
                quadTo(755f, 675f, 747f, 661f)
                lineTo(480f, 200f)
                lineTo(428f, 290f)
                quadTo(420f, 303f, 408.5f, 304f)
                quadTo(397f, 305f, 387f, 300f)
                quadTo(377f, 295f, 372.5f, 284f)
                quadTo(368f, 273f, 376f, 260f)
                lineTo(454f, 125f)
                quadTo(459f, 117f, 465.5f, 113.5f)
                quadTo(472f, 110f, 480f, 110f)
                quadTo(488f, 110f, 494.5f, 113.5f)
                close()
                moveTo(144f, 780f)
                lineTo(694f, 780f)
                lineTo(346f, 432f)
                lineTo(144f, 780f)
                close()
                moveTo(816f, 901f)
                lineTo(754f, 840f)
                lineTo(92f, 840f)
                quadTo(75f, 840f, 66f, 825f)
                quadTo(57f, 810f, 66f, 795f)
                lineTo(302f, 388f)
                lineTo(58f, 144f)
                quadTo(49f, 135f, 49.5f, 122.5f)
                quadTo(50f, 110f, 59f, 101f)
                quadTo(68f, 92f, 80.5f, 92f)
                quadTo(93f, 92f, 102f, 101f)
                lineTo(859f, 859f)
                quadTo(868f, 868f, 868f, 880f)
                quadTo(868f, 892f, 859f, 901f)
                quadTo(850f, 910f, 837.5f, 910f)
                quadTo(825f, 910f, 816f, 901f)
                close()
                moveTo(520f, 606f)
                close()
                moveTo(578f, 493f)
                close()
            }
        }.build()
        return _WarningOff!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOff: ImageVector? = null
