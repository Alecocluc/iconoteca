package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BatteryUnknown: ImageVector
    get() {
        if (_BatteryUnknown != null) {
            return _BatteryUnknown!!
        }
        _BatteryUnknown = ImageVector.Builder(
            name = "BatteryUnknown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(656f, 778f)
                quadTo(656f, 764f, 656.5f, 750.5f)
                quadTo(657f, 737f, 664f, 725f)
                quadTo(674f, 708f, 689.5f, 696f)
                quadTo(705f, 684f, 716f, 668f)
                quadTo(719f, 664f, 723f, 645f)
                quadTo(723f, 628f, 710f, 617f)
                quadTo(697f, 606f, 680f, 606f)
                quadTo(663f, 606f, 650f, 617f)
                quadTo(637f, 628f, 632f, 645f)
                lineTo(588f, 626f)
                quadTo(598f, 596f, 623f, 578f)
                quadTo(648f, 560f, 680f, 560f)
                quadTo(717f, 560f, 744.5f, 584f)
                quadTo(772f, 608f, 772f, 644f)
                quadTo(772f, 655f, 769f, 664.5f)
                quadTo(766f, 674f, 760f, 682f)
                quadTo(749f, 698f, 734f, 710.5f)
                quadTo(719f, 723f, 710f, 740f)
                quadTo(704f, 751f, 704f, 778f)
                lineTo(656f, 778f)
                close()
                moveTo(656f, 870.5f)
                quadTo(646f, 861f, 646f, 847f)
                quadTo(646f, 833f, 656f, 823f)
                quadTo(666f, 813f, 680f, 813f)
                quadTo(694f, 813f, 703.5f, 823f)
                quadTo(713f, 833f, 713f, 847f)
                quadTo(713f, 861f, 703.5f, 870.5f)
                quadTo(694f, 880f, 680f, 880f)
                quadTo(666f, 880f, 656f, 870.5f)
                close()
                moveTo(340f, 820f)
                close()
                moveTo(310f, 880f)
                quadTo(297.25f, 880f, 288.63f, 871.37f)
                quadTo(280f, 862.75f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161.25f, 288.63f, 152.62f)
                quadTo(297.25f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(662.75f, 144f, 671.38f, 152.62f)
                quadTo(680f, 161.25f, 680f, 174f)
                lineTo(680f, 507f)
                quadTo(664f, 507f, 649f, 509f)
                quadTo(634f, 511f, 620f, 516f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(492f, 820f)
                quadTo(501f, 837f, 513f, 852f)
                quadTo(525f, 867f, 539f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryUnknown!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryUnknown: ImageVector? = null
