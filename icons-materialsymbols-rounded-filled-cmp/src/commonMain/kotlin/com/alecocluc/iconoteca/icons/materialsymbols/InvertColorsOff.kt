package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InvertColorsOff: ImageVector
    get() {
        if (_InvertColorsOff != null) {
            return _InvertColorsOff!!
        }
        _InvertColorsOff = ImageVector.Builder(
            name = "InvertColorsOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(706f, 302f)
                quadTo(752f, 347f, 776f, 408.5f)
                quadTo(800f, 470f, 800f, 526f)
                quadTo(800f, 554f, 795f, 582.5f)
                quadTo(790f, 611f, 780f, 637f)
                quadTo(776f, 648f, 767.5f, 653.5f)
                quadTo(759f, 659f, 748f, 659f)
                quadTo(740f, 659f, 733f, 656f)
                quadTo(726f, 653f, 720f, 647f)
                lineTo(498f, 425f)
                quadTo(490f, 417f, 485f, 405.5f)
                quadTo(480f, 394f, 480f, 382f)
                lineTo(480f, 164f)
                lineTo(379f, 264f)
                quadTo(370f, 273f, 358f, 273f)
                quadTo(346f, 273f, 337f, 264f)
                quadTo(328f, 255f, 328f, 242.5f)
                quadTo(328f, 230f, 337f, 221f)
                lineTo(448f, 111f)
                quadTo(455f, 104f, 463.5f, 101f)
                quadTo(472f, 98f, 480f, 98f)
                quadTo(488f, 98f, 496.5f, 101f)
                quadTo(505f, 104f, 512f, 111f)
                lineTo(706f, 302f)
                close()
                moveTo(480f, 840f)
                quadTo(348f, 840f, 254f, 748.5f)
                quadTo(160f, 657f, 160f, 525f)
                quadTo(160f, 474f, 176f, 425f)
                quadTo(192f, 376f, 230f, 328f)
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
                quadTo(631f, 808f, 581.5f, 824f)
                quadTo(532f, 840f, 480f, 840f)
                close()
                moveTo(480f, 780f)
                lineTo(480f, 577f)
                lineTo(273f, 370f)
                quadTo(243f, 407f, 231.5f, 447f)
                quadTo(220f, 487f, 220f, 525f)
                quadTo(220f, 632f, 296.5f, 706f)
                quadTo(373f, 780f, 480f, 780f)
                close()
            }
        }.build()
        return _InvertColorsOff!!
    }

@Suppress("ObjectPropertyName")
private var _InvertColorsOff: ImageVector? = null
