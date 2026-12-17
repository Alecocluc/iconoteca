package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InvertColorsOff: ImageVector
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
                moveTo(757f, 684f)
                lineTo(480f, 407f)
                lineTo(480f, 164f)
                lineTo(358f, 285f)
                lineTo(315f, 242f)
                lineTo(480f, 80f)
                lineTo(706f, 302f)
                quadTo(752f, 347f, 776f, 408.5f)
                quadTo(800f, 470f, 800f, 526f)
                quadTo(800f, 568f, 788f, 611.5f)
                quadTo(776f, 655f, 757f, 684f)
                close()
                moveTo(806f, 904f)
                lineTo(676f, 774f)
                quadTo(631f, 808f, 581.5f, 824f)
                quadTo(532f, 840f, 480f, 840f)
                quadTo(348f, 840f, 254f, 748.5f)
                quadTo(160f, 657f, 160f, 525f)
                quadTo(160f, 474f, 176f, 425f)
                quadTo(192f, 376f, 230f, 328f)
                lineTo(57f, 155f)
                lineTo(100f, 112f)
                lineTo(849f, 861f)
                lineTo(806f, 904f)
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
