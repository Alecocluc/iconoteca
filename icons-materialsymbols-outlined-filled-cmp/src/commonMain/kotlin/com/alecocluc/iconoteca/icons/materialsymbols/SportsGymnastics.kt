package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsGymnastics: ImageVector
    get() {
        if (_SportsGymnastics != null) {
            return _SportsGymnastics!!
        }
        _SportsGymnastics = ImageVector.Builder(
            name = "SportsGymnastics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 880f)
                lineTo(470f, 482f)
                lineTo(321f, 430f)
                lineTo(40f, 430f)
                lineTo(40f, 370f)
                lineTo(283f, 370f)
                lineTo(558f, 173f)
                lineTo(597f, 219f)
                lineTo(448f, 326f)
                lineTo(545f, 360f)
                lineTo(885f, 160f)
                lineTo(920f, 202f)
                lineTo(574f, 453f)
                lineTo(550f, 880f)
                lineTo(490f, 880f)
                close()
                moveTo(240.08f, 313f)
                quadTo(210f, 313f, 188.5f, 291.58f)
                quadTo(167f, 270.16f, 167f, 240.08f)
                quadTo(167f, 210f, 188.42f, 188.5f)
                quadTo(209.84f, 167f, 239.92f, 167f)
                quadTo(270f, 167f, 291.5f, 188.42f)
                quadTo(313f, 209.84f, 313f, 239.92f)
                quadTo(313f, 270f, 291.58f, 291.5f)
                quadTo(270.16f, 313f, 240.08f, 313f)
                close()
            }
        }.build()
        return _SportsGymnastics!!
    }

@Suppress("ObjectPropertyName")
private var _SportsGymnastics: ImageVector? = null
