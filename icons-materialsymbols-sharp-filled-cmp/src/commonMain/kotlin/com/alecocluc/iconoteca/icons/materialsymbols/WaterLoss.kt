package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WaterLoss: ImageVector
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
                moveTo(208f, 880f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(752f, 880f)
                lineTo(208f, 880f)
                close()
            }
        }.build()
        return _WaterLoss!!
    }

@Suppress("ObjectPropertyName")
private var _WaterLoss: ImageVector? = null
