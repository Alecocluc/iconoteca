package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WaterLoss: ImageVector
    get() {
        if (_WaterLoss != null) {
            return _WaterLoss!!
        }
        _WaterLoss = ImageVector.Builder(
            name = "WaterLoss",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 620f)
                quadTo(287f, 596f, 339f, 583f)
                quadTo(391f, 570f, 444f, 570f)
                quadTo(474f, 570f, 503.5f, 574f)
                quadTo(533f, 578f, 560f, 586f)
                quadTo(611f, 600f, 638f, 605f)
                quadTo(665f, 610f, 696f, 610f)
                lineTo(721f, 610f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(240f, 620f)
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
        return _WaterLoss!!
    }

@Suppress("ObjectPropertyName")
private var _WaterLoss: ImageVector? = null
