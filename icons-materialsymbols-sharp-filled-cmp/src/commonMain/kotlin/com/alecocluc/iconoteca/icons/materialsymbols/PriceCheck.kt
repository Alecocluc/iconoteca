package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PriceCheck: ImageVector
    get() {
        if (_PriceCheck != null) {
            return _PriceCheck!!
        }
        _PriceCheck = ImageVector.Builder(
            name = "PriceCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 598f)
                lineTo(270f, 553f)
                lineTo(160f, 553f)
                lineTo(160f, 493f)
                lineTo(380f, 493f)
                lineTo(380f, 388f)
                lineTo(160f, 388f)
                lineTo(160f, 163f)
                lineTo(270f, 163f)
                lineTo(270f, 118f)
                lineTo(330f, 118f)
                lineTo(330f, 163f)
                lineTo(440f, 163f)
                lineTo(440f, 223f)
                lineTo(220f, 223f)
                lineTo(220f, 328f)
                lineTo(440f, 328f)
                lineTo(440f, 553f)
                lineTo(330f, 553f)
                lineTo(330f, 598f)
                lineTo(270f, 598f)
                close()
                moveTo(558f, 838f)
                lineTo(388f, 668f)
                lineTo(430f, 626f)
                lineTo(558f, 754f)
                lineTo(798f, 514f)
                lineTo(840f, 556f)
                lineTo(558f, 838f)
                close()
            }
        }.build()
        return _PriceCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PriceCheck: ImageVector? = null
