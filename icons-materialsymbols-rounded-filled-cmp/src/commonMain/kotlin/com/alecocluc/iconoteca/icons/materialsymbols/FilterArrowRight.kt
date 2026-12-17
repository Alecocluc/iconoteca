package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FilterArrowRight: ImageVector
    get() {
        if (_FilterArrowRight != null) {
            return _FilterArrowRight!!
        }
        _FilterArrowRight = ImageVector.Builder(
            name = "FilterArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(805f, 635f)
                lineTo(646f, 635f)
                quadTo(633f, 635f, 624.5f, 626.5f)
                quadTo(616f, 618f, 616f, 605f)
                quadTo(616f, 592f, 624.5f, 583.5f)
                quadTo(633f, 575f, 646f, 575f)
                lineTo(805f, 575f)
                lineTo(749f, 519f)
                quadTo(740f, 510f, 740f, 498f)
                quadTo(740f, 486f, 749f, 477f)
                quadTo(758f, 468f, 770.5f, 468f)
                quadTo(783f, 468f, 792f, 477f)
                lineTo(899f, 584f)
                quadTo(904f, 589f, 906f, 594f)
                quadTo(908f, 599f, 908f, 605f)
                quadTo(908f, 611f, 906f, 616f)
                quadTo(904f, 621f, 899f, 626f)
                lineTo(791f, 733f)
                quadTo(782f, 741f, 770f, 741.5f)
                quadTo(758f, 742f, 749f, 733f)
                quadTo(740f, 724f, 740f, 712f)
                quadTo(740f, 700f, 749f, 691f)
                lineTo(805f, 635f)
                close()
                moveTo(439f, 512f)
                lineTo(666f, 220f)
                lineTo(212f, 220f)
                lineTo(439f, 512f)
                close()
                moveTo(368f, 518f)
                lineTo(126f, 208f)
                quadTo(123f, 203f, 121.5f, 199f)
                quadTo(120f, 195f, 120f, 190f)
                quadTo(120f, 178f, 128f, 169f)
                quadTo(136f, 160f, 150f, 160f)
                lineTo(729f, 160f)
                quadTo(743f, 160f, 751f, 169f)
                quadTo(759f, 178f, 759f, 190f)
                quadTo(759f, 195f, 757.5f, 199f)
                quadTo(756f, 203f, 753f, 208f)
                lineTo(511f, 518f)
                lineTo(511f, 770f)
                quadTo(511f, 783f, 502.5f, 791.5f)
                quadTo(494f, 800f, 481f, 800f)
                lineTo(398f, 800f)
                quadTo(385f, 800f, 376.5f, 791.5f)
                quadTo(368f, 783f, 368f, 770f)
                lineTo(368f, 518f)
                close()
            }
        }.build()
        return _FilterArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _FilterArrowRight: ImageVector? = null
