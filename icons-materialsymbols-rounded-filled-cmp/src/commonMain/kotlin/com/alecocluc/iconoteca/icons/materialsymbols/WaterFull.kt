package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WaterFull: ImageVector
    get() {
        if (_WaterFull != null) {
            return _WaterFull!!
        }
        _WaterFull = ImageVector.Builder(
            name = "WaterFull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211f, 357f)
                quadTo(262f, 325f, 322.5f, 308f)
                quadTo(383f, 291f, 444f, 290f)
                quadTo(474f, 290f, 503.5f, 294f)
                quadTo(533f, 298f, 560f, 306f)
                quadTo(611f, 320f, 638f, 325f)
                quadTo(665f, 330f, 696f, 330f)
                lineTo(752f, 330f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(211f, 357f)
                close()
                moveTo(262f, 880f)
                quadTo(239f, 880f, 221.5f, 865f)
                quadTo(204f, 850f, 202f, 827f)
                lineTo(128f, 154f)
                quadTo(125f, 124f, 145f, 102f)
                quadTo(165f, 80f, 195f, 80f)
                lineTo(765f, 80f)
                quadTo(795f, 80f, 815f, 102f)
                quadTo(835f, 124f, 832f, 154f)
                lineTo(758f, 827f)
                quadTo(756f, 850f, 738.5f, 865f)
                quadTo(721f, 880f, 698f, 880f)
                lineTo(262f, 880f)
                close()
            }
        }.build()
        return _WaterFull!!
    }

@Suppress("ObjectPropertyName")
private var _WaterFull: ImageVector? = null
