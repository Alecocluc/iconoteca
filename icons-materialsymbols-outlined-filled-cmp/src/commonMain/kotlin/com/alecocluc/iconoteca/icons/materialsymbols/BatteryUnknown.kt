package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryUnknown: ImageVector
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
                moveTo(310f, 880f)
                quadTo(297f, 880f, 288.5f, 871.5f)
                quadTo(280f, 863f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161f, 288.5f, 152.5f)
                quadTo(297f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(663f, 144f, 671.5f, 152.5f)
                quadTo(680f, 161f, 680f, 174f)
                lineTo(680f, 507f)
                quadTo(592f, 507f, 529.5f, 569.5f)
                quadTo(467f, 632f, 467f, 721f)
                quadTo(467f, 769f, 486.5f, 810f)
                quadTo(506f, 851f, 539f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryUnknown!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryUnknown: ImageVector? = null
