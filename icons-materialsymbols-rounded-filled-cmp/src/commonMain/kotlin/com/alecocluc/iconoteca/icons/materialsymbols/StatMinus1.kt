package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StatMinus1: ImageVector
    get() {
        if (_StatMinus1 != null) {
            return _StatMinus1!!
        }
        _StatMinus1 = ImageVector.Builder(
            name = "StatMinus1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469f, 589f)
                quadTo(464f, 587f, 459f, 582f)
                lineTo(261f, 384f)
                quadTo(252f, 375f, 252f, 363f)
                quadTo(252f, 351f, 261f, 342f)
                quadTo(270f, 333f, 282f, 333f)
                quadTo(294f, 333f, 303f, 342f)
                lineTo(480f, 519f)
                lineTo(657f, 342f)
                quadTo(666f, 333f, 678f, 333f)
                quadTo(690f, 333f, 699f, 342f)
                quadTo(708f, 351f, 708f, 363f)
                quadTo(708f, 375f, 699f, 384f)
                lineTo(501f, 582f)
                quadTo(496f, 587f, 491f, 589f)
                quadTo(486f, 591f, 480f, 591f)
                quadTo(474f, 591f, 469f, 589f)
                close()
            }
        }.build()
        return _StatMinus1!!
    }

@Suppress("ObjectPropertyName")
private var _StatMinus1: ImageVector? = null
