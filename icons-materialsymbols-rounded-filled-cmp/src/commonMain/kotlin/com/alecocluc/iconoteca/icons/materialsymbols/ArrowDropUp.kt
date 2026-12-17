package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowDropUp: ImageVector
    get() {
        if (_ArrowDropUp != null) {
            return _ArrowDropUp!!
        }
        _ArrowDropUp = ImageVector.Builder(
            name = "ArrowDropUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(316f, 560f)
                quadTo(309.25f, 560f, 305.13f, 555.36f)
                quadTo(301f, 550.73f, 301f, 544.55f)
                quadTo(301f, 543f, 306f, 534f)
                lineTo(464f, 377f)
                quadTo(467f, 374f, 471.06f, 372f)
                quadTo(475.13f, 370f, 480f, 370f)
                quadTo(484.88f, 370f, 488.94f, 372f)
                quadTo(493f, 374f, 496f, 377f)
                lineTo(654f, 534f)
                quadTo(656f, 536f, 657.5f, 538.76f)
                quadTo(659f, 541.53f, 659f, 544.68f)
                quadTo(659f, 551f, 654.88f, 555.5f)
                quadTo(650.75f, 560f, 644f, 560f)
                lineTo(316f, 560f)
                close()
            }
        }.build()
        return _ArrowDropUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDropUp: ImageVector? = null
