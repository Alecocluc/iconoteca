package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EraserSize3: ImageVector
    get() {
        if (_EraserSize3 != null) {
            return _EraserSize3!!
        }
        _EraserSize3 = ImageVector.Builder(
            name = "EraserSize3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(335f, 760f)
                quadTo(279f, 760f, 239.5f, 721f)
                quadTo(200f, 682f, 200f, 626f)
                quadTo(200f, 600f, 210f, 575.5f)
                quadTo(220f, 551f, 240f, 531f)
                lineTo(531f, 239f)
                quadTo(551f, 219f, 575.5f, 209.5f)
                quadTo(600f, 200f, 626f, 200f)
                quadTo(682f, 200f, 721f, 239f)
                quadTo(760f, 278f, 760f, 334f)
                quadTo(760f, 360f, 750.5f, 384.5f)
                quadTo(741f, 409f, 721f, 429f)
                lineTo(429f, 721f)
                quadTo(409f, 741f, 385f, 750.5f)
                quadTo(361f, 760f, 335f, 760f)
                close()
            }
        }.build()
        return _EraserSize3!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSize3: ImageVector? = null
