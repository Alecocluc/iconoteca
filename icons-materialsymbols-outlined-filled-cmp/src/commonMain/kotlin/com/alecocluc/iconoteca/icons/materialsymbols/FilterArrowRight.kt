package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FilterArrowRight: ImageVector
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
                moveTo(770f, 754f)
                lineTo(728f, 712f)
                lineTo(805f, 635f)
                lineTo(616f, 635f)
                lineTo(616f, 575f)
                lineTo(805f, 575f)
                lineTo(728f, 498f)
                lineTo(770f, 455f)
                lineTo(920f, 605f)
                lineTo(770f, 754f)
                close()
                moveTo(439f, 512f)
                lineTo(666f, 220f)
                lineTo(212f, 220f)
                lineTo(439f, 512f)
                close()
            }
        }.build()
        return _FilterArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _FilterArrowRight: ImageVector? = null
