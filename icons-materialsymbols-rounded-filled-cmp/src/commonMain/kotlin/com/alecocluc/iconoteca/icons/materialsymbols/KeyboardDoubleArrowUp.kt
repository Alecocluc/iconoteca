package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardDoubleArrowUp: ImageVector
    get() {
        if (_KeyboardDoubleArrowUp != null) {
            return _KeyboardDoubleArrowUp!!
        }
        _KeyboardDoubleArrowUp = ImageVector.Builder(
            name = "KeyboardDoubleArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 537f)
                lineTo(303f, 714f)
                quadTo(294f, 723f, 282f, 723f)
                quadTo(270f, 723f, 261f, 714f)
                quadTo(252f, 705f, 252f, 693f)
                quadTo(252f, 681f, 261f, 672f)
                lineTo(459f, 474f)
                quadTo(464f, 469f, 469f, 467f)
                quadTo(474f, 465f, 480f, 465f)
                quadTo(486f, 465f, 491f, 467f)
                quadTo(496f, 469f, 501f, 474f)
                lineTo(699f, 672f)
                quadTo(708f, 681f, 708f, 693f)
                quadTo(708f, 705f, 699f, 714f)
                quadTo(690f, 723f, 678f, 723f)
                quadTo(666f, 723f, 657f, 714f)
                lineTo(480f, 537f)
                close()
                moveTo(480f, 284f)
                lineTo(303f, 461f)
                quadTo(294f, 470f, 282f, 470f)
                quadTo(270f, 470f, 261f, 461f)
                quadTo(252f, 452f, 252f, 440f)
                quadTo(252f, 428f, 261f, 419f)
                lineTo(459f, 221f)
                quadTo(464f, 216f, 469f, 214f)
                quadTo(474f, 212f, 480f, 212f)
                quadTo(486f, 212f, 491f, 214f)
                quadTo(496f, 216f, 501f, 221f)
                lineTo(699f, 419f)
                quadTo(708f, 428f, 708f, 440f)
                quadTo(708f, 452f, 699f, 461f)
                quadTo(690f, 470f, 678f, 470f)
                quadTo(666f, 470f, 657f, 461f)
                lineTo(480f, 284f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowUp: ImageVector? = null
