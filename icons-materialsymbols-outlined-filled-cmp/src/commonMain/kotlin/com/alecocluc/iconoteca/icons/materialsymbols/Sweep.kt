package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Sweep: ImageVector
    get() {
        if (_Sweep != null) {
            return _Sweep!!
        }
        _Sweep = ImageVector.Builder(
            name = "Sweep",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(411f, 720f)
                lineTo(411f, 660f)
                lineTo(633f, 660f)
                lineTo(633f, 720f)
                lineTo(411f, 720f)
                close()
                moveTo(241f, 720f)
                lineTo(15f, 494f)
                lineTo(58f, 452f)
                lineTo(241f, 635f)
                lineTo(636f, 240f)
                lineTo(678f, 283f)
                lineTo(241f, 720f)
                close()
                moveTo(573f, 545f)
                lineTo(573f, 485f)
                lineTo(798f, 485f)
                lineTo(798f, 545f)
                lineTo(573f, 545f)
                close()
                moveTo(738f, 370f)
                lineTo(738f, 310f)
                lineTo(960f, 310f)
                lineTo(960f, 370f)
                lineTo(738f, 370f)
                close()
            }
        }.build()
        return _Sweep!!
    }

@Suppress("ObjectPropertyName")
private var _Sweep: ImageVector? = null
