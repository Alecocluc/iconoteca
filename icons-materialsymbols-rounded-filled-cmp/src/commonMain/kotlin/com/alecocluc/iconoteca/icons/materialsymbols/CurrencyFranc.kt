package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CurrencyFranc: ImageVector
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
                moveTo(290f, 810f)
                lineTo(290f, 710f)
                lineTo(230f, 710f)
                quadTo(217.25f, 710f, 208.63f, 701.32f)
                quadTo(200f, 692.65f, 200f, 679.82f)
                quadTo(200f, 667f, 208.63f, 658.5f)
                quadTo(217.25f, 650f, 230f, 650f)
                lineTo(290f, 650f)
                lineTo(290f, 150f)
                quadTo(290f, 137.25f, 298.63f, 128.62f)
                quadTo(307.25f, 120f, 320f, 120f)
                lineTo(690f, 120f)
                quadTo(702.75f, 120f, 711.38f, 128.68f)
                quadTo(720f, 137.35f, 720f, 150.18f)
                quadTo(720f, 163f, 711.38f, 171.5f)
                quadTo(702.75f, 180f, 690f, 180f)
                lineTo(350f, 180f)
                lineTo(350f, 450f)
                lineTo(650f, 450f)
                quadTo(662.75f, 450f, 671.38f, 458.68f)
                quadTo(680f, 467.35f, 680f, 480.18f)
                quadTo(680f, 493f, 671.38f, 501.5f)
                quadTo(662.75f, 510f, 650f, 510f)
                lineTo(350f, 510f)
                lineTo(350f, 650f)
                lineTo(480f, 650f)
                quadTo(492.75f, 650f, 501.38f, 658.68f)
                quadTo(510f, 667.35f, 510f, 680.18f)
                quadTo(510f, 693f, 501.38f, 701.5f)
                quadTo(492.75f, 710f, 480f, 710f)
                lineTo(350f, 710f)
                lineTo(350f, 810f)
                quadTo(350f, 822.75f, 341.32f, 831.37f)
                quadTo(332.65f, 840f, 319.82f, 840f)
                quadTo(307f, 840f, 298.5f, 831.37f)
                quadTo(290f, 822.75f, 290f, 810f)
                close()
            }
        }.build()
        return _CurrencyFranc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyFranc: ImageVector? = null
