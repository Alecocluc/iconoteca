package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowUpwardAlt: ImageVector
    get() {
        if (_ArrowUpwardAlt != null) {
            return _ArrowUpwardAlt!!
        }
        _ArrowUpwardAlt = ImageVector.Builder(
            name = "ArrowUpwardAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 316f)
                lineTo(303f, 462f)
                quadTo(294f, 471f, 282f, 470.5f)
                quadTo(270f, 470f, 261f, 461f)
                quadTo(252f, 452f, 252f, 440f)
                quadTo(252f, 428f, 261f, 419f)
                lineTo(460f, 220f)
                quadTo(469f, 211f, 481f, 211f)
                quadTo(493f, 211f, 502f, 220f)
                lineTo(701f, 419f)
                quadTo(710f, 428f, 710f, 440f)
                quadTo(710f, 452f, 701f, 461f)
                quadTo(692f, 470f, 680f, 470f)
                quadTo(668f, 470f, 659f, 461f)
                lineTo(512f, 314f)
                lineTo(512f, 686f)
                quadTo(512f, 699f, 503.5f, 707.5f)
                quadTo(495f, 716f, 482f, 716f)
                quadTo(469f, 716f, 460.5f, 707.5f)
                quadTo(452f, 699f, 452f, 686f)
                lineTo(452f, 316f)
                close()
            }
        }.build()
        return _ArrowUpwardAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpwardAlt: ImageVector? = null
