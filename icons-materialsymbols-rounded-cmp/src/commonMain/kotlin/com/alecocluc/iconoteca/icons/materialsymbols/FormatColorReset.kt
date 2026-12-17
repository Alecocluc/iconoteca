package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FormatColorReset: ImageVector
    get() {
        if (_FormatColorReset != null) {
            return _FormatColorReset!!
        }
        _FormatColorReset = ImageVector.Builder(
            name = "FormatColorReset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(348f, 840f, 254f, 748.5f)
                quadTo(160f, 657f, 160f, 525f)
                quadTo(160f, 468f, 177f, 419f)
                quadTo(194f, 370f, 230f, 328f)
                lineTo(78f, 176f)
                quadTo(69f, 167f, 69f, 154.5f)
                quadTo(69f, 142f, 78f, 133f)
                quadTo(87f, 124f, 99.5f, 124f)
                quadTo(112f, 124f, 121f, 133f)
                lineTo(828f, 840f)
                quadTo(837f, 849f, 837f, 861f)
                quadTo(837f, 873f, 828f, 882f)
                quadTo(819f, 891f, 806.5f, 891f)
                quadTo(794f, 891f, 785f, 882f)
                lineTo(676f, 774f)
                quadTo(637f, 806f, 585.5f, 823f)
                quadTo(534f, 840f, 480f, 840f)
                close()
                moveTo(480f, 780f)
                quadTo(526f, 780f, 565.5f, 768f)
                quadTo(605f, 756f, 634f, 731f)
                lineTo(273f, 370f)
                quadTo(249f, 399f, 234.5f, 437.5f)
                quadTo(220f, 476f, 220f, 525f)
                quadTo(220f, 632f, 296.5f, 706f)
                quadTo(373f, 780f, 480f, 780f)
                close()
                moveTo(454f, 538f)
                close()
                moveTo(705f, 302f)
                quadTo(777f, 373f, 793.5f, 462f)
                quadTo(810f, 551f, 777f, 640f)
                quadTo(773f, 649f, 766f, 655.5f)
                quadTo(759f, 662f, 748f, 662f)
                quadTo(731f, 662f, 722.5f, 648f)
                quadTo(714f, 634f, 720f, 620f)
                quadTo(749f, 548f, 733.5f, 473f)
                quadTo(718f, 398f, 661f, 343f)
                lineTo(480f, 164f)
                lineTo(380f, 265f)
                quadTo(371f, 274f, 359f, 274f)
                quadTo(347f, 274f, 338f, 265f)
                quadTo(329f, 256f, 329f, 243.5f)
                quadTo(329f, 231f, 338f, 222f)
                lineTo(448f, 111f)
                quadTo(455f, 104f, 463.5f, 101f)
                quadTo(472f, 98f, 480f, 98f)
                quadTo(488f, 98f, 496.5f, 101f)
                quadTo(505f, 104f, 512f, 111f)
                lineTo(705f, 302f)
                close()
                moveTo(569f, 392f)
                close()
            }
        }.build()
        return _FormatColorReset!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorReset: ImageVector? = null
