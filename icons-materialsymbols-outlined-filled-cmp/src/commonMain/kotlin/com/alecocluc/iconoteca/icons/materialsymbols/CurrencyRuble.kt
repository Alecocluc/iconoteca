package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyRuble: ImageVector
    get() {
        if (_CurrencyRuble != null) {
            return _CurrencyRuble!!
        }
        _CurrencyRuble = ImageVector.Builder(
            name = "CurrencyRuble",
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
                lineTo(290f, 540f)
                lineTo(200f, 540f)
                lineTo(200f, 480f)
                lineTo(290f, 480f)
                lineTo(290f, 120f)
                lineTo(550f, 120f)
                quadTo(637.82f, 120f, 698.91f, 181.13f)
                quadTo(760f, 242.26f, 760f, 330.13f)
                quadTo(760f, 418f, 698.91f, 479f)
                quadTo(637.82f, 540f, 550f, 540f)
                lineTo(350f, 540f)
                lineTo(350f, 650f)
                lineTo(520f, 650f)
                lineTo(520f, 710f)
                lineTo(350f, 710f)
                lineTo(350f, 840f)
                lineTo(290f, 840f)
                close()
                moveTo(350f, 480f)
                lineTo(550f, 480f)
                quadTo(613f, 480f, 656.5f, 436.5f)
                quadTo(700f, 393f, 700f, 330f)
                quadTo(700f, 267f, 656.5f, 223.5f)
                quadTo(613f, 180f, 550f, 180f)
                lineTo(350f, 180f)
                lineTo(350f, 480f)
                close()
            }
        }.build()
        return _CurrencyRuble!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRuble: ImageVector? = null
