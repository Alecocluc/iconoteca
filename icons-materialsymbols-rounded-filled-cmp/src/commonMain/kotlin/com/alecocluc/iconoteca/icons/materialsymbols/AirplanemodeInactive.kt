package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirplanemodeInactive: ImageVector
    get() {
        if (_AirplanemodeInactive != null) {
            return _AirplanemodeInactive!!
        }
        _AirplanemodeInactive = ImageVector.Builder(
            name = "AirplanemodeInactive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(551f, 339f)
                lineTo(862f, 556f)
                quadTo(870f, 562f, 875f, 570.5f)
                quadTo(880f, 579f, 880f, 590f)
                lineTo(880f, 609f)
                quadTo(880f, 632f, 861.5f, 643.5f)
                quadTo(843f, 655f, 823f, 647f)
                lineTo(648f, 578f)
                lineTo(409f, 339f)
                lineTo(409f, 151f)
                quadTo(409f, 122f, 430f, 101f)
                quadTo(451f, 80f, 480f, 80f)
                quadTo(509f, 80f, 530f, 101f)
                quadTo(551f, 122f, 551f, 151f)
                lineTo(551f, 339f)
                close()
                moveTo(480f, 821f)
                lineTo(329f, 867f)
                quadTo(312f, 872f, 298.5f, 861.5f)
                quadTo(285f, 851f, 285f, 834f)
                lineTo(285f, 815f)
                quadTo(285f, 807f, 289f, 799.5f)
                quadTo(293f, 792f, 300f, 787f)
                lineTo(409f, 711f)
                lineTo(409f, 539f)
                lineTo(137f, 649f)
                quadTo(117f, 657f, 98.5f, 645f)
                quadTo(80f, 633f, 80f, 610f)
                lineTo(80f, 592f)
                quadTo(80f, 581f, 85f, 572.5f)
                quadTo(90f, 564f, 98f, 558f)
                lineTo(310f, 408f)
                lineTo(77f, 175f)
                quadTo(68f, 166f, 68f, 154f)
                quadTo(68f, 142f, 77f, 133f)
                quadTo(86f, 124f, 98f, 124f)
                quadTo(110f, 124f, 119f, 133f)
                lineTo(827f, 842f)
                quadTo(836f, 851f, 836f, 863.5f)
                quadTo(836f, 876f, 827f, 884f)
                quadTo(819f, 892f, 806f, 891.5f)
                quadTo(793f, 891f, 785f, 883f)
                lineTo(551f, 649f)
                lineTo(551f, 711f)
                lineTo(659f, 785f)
                quadTo(666f, 790f, 670f, 797.5f)
                quadTo(674f, 805f, 674f, 813f)
                lineTo(674f, 833f)
                quadTo(674f, 850f, 660.5f, 860f)
                quadTo(647f, 870f, 630f, 865f)
                lineTo(480f, 821f)
                close()
            }
        }.build()
        return _AirplanemodeInactive!!
    }

@Suppress("ObjectPropertyName")
private var _AirplanemodeInactive: ImageVector? = null
