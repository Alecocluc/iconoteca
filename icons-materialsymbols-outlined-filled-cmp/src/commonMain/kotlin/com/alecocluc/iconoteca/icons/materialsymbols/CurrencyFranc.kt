package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyFranc: ImageVector
    get() {
        if (_CurrencyFranc != null) {
            return _CurrencyFranc!!
        }
        _CurrencyFranc = ImageVector.Builder(
            name = "CurrencyFranc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 840f)
                lineTo(290f, 710f)
                lineTo(200f, 710f)
                lineTo(200f, 650f)
                lineTo(290f, 650f)
                lineTo(290f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 180f)
                lineTo(350f, 180f)
                lineTo(350f, 450f)
                lineTo(680f, 450f)
                lineTo(680f, 510f)
                lineTo(350f, 510f)
                lineTo(350f, 650f)
                lineTo(510f, 650f)
                lineTo(510f, 710f)
                lineTo(350f, 710f)
                lineTo(350f, 840f)
                lineTo(290f, 840f)
                close()
            }
        }.build()
        return _CurrencyFranc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyFranc: ImageVector? = null
