package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CurrencyRuble: ImageVector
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
                moveTo(290f, 810f)
                lineTo(290f, 710f)
                lineTo(230f, 710f)
                quadTo(217.25f, 710f, 208.63f, 701.32f)
                quadTo(200f, 692.65f, 200f, 679.82f)
                quadTo(200f, 667f, 208.63f, 658.5f)
                quadTo(217.25f, 650f, 230f, 650f)
                lineTo(290f, 650f)
                lineTo(290f, 540f)
                lineTo(230f, 540f)
                quadTo(217.25f, 540f, 208.63f, 531.32f)
                quadTo(200f, 522.65f, 200f, 509.82f)
                quadTo(200f, 497f, 208.63f, 488.5f)
                quadTo(217.25f, 480f, 230f, 480f)
                lineTo(290f, 480f)
                lineTo(290f, 150f)
                quadTo(290f, 137.25f, 298.63f, 128.62f)
                quadTo(307.25f, 120f, 320f, 120f)
                lineTo(550f, 120f)
                quadTo(637.82f, 120f, 698.91f, 181.13f)
                quadTo(760f, 242.26f, 760f, 330.13f)
                quadTo(760f, 418f, 698.91f, 479f)
                quadTo(637.82f, 540f, 550f, 540f)
                lineTo(350f, 540f)
                lineTo(350f, 650f)
                lineTo(490f, 650f)
                quadTo(502.75f, 650f, 511.38f, 658.68f)
                quadTo(520f, 667.35f, 520f, 680.18f)
                quadTo(520f, 693f, 511.38f, 701.5f)
                quadTo(502.75f, 710f, 490f, 710f)
                lineTo(350f, 710f)
                lineTo(350f, 810f)
                quadTo(350f, 822.75f, 341.32f, 831.37f)
                quadTo(332.65f, 840f, 319.82f, 840f)
                quadTo(307f, 840f, 298.5f, 831.37f)
                quadTo(290f, 822.75f, 290f, 810f)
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
