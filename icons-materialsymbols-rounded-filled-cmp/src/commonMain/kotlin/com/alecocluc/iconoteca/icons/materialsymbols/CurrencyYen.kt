package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CurrencyYen: ImageVector
    get() {
        if (_CurrencyYen != null) {
            return _CurrencyYen!!
        }
        _CurrencyYen = ImageVector.Builder(
            name = "CurrencyYen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 810f)
                lineTo(450f, 690f)
                lineTo(270f, 690f)
                quadTo(257.25f, 690f, 248.63f, 681.32f)
                quadTo(240f, 672.65f, 240f, 659.82f)
                quadTo(240f, 647f, 248.63f, 638.5f)
                quadTo(257.25f, 630f, 270f, 630f)
                lineTo(450f, 630f)
                lineTo(450f, 530f)
                lineTo(270f, 530f)
                quadTo(257.25f, 530f, 248.63f, 521.32f)
                quadTo(240f, 512.65f, 240f, 499.82f)
                quadTo(240f, 487f, 248.63f, 478.5f)
                quadTo(257.25f, 470f, 270f, 470f)
                lineTo(421f, 470f)
                lineTo(229f, 166f)
                quadTo(219f, 151f, 227.53f, 135.5f)
                quadTo(236.05f, 120f, 253.84f, 120f)
                quadTo(262f, 120f, 269.04f, 123.68f)
                quadTo(276.09f, 127.37f, 280f, 134f)
                lineTo(480f, 451f)
                lineTo(680f, 134f)
                quadTo(683.82f, 127.37f, 690.71f, 123.68f)
                quadTo(697.59f, 120f, 706f, 120f)
                quadTo(723.87f, 120f, 732.44f, 135.5f)
                quadTo(741f, 151f, 731f, 166f)
                lineTo(539f, 470f)
                lineTo(690f, 470f)
                quadTo(702.75f, 470f, 711.38f, 478.68f)
                quadTo(720f, 487.35f, 720f, 500.18f)
                quadTo(720f, 513f, 711.38f, 521.5f)
                quadTo(702.75f, 530f, 690f, 530f)
                lineTo(510f, 530f)
                lineTo(510f, 630f)
                lineTo(690f, 630f)
                quadTo(702.75f, 630f, 711.38f, 638.68f)
                quadTo(720f, 647.35f, 720f, 660.18f)
                quadTo(720f, 673f, 711.38f, 681.5f)
                quadTo(702.75f, 690f, 690f, 690f)
                lineTo(510f, 690f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                close()
            }
        }.build()
        return _CurrencyYen!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYen: ImageVector? = null
