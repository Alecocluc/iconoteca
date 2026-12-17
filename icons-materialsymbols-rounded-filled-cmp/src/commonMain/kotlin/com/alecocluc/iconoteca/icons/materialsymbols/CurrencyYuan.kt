package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CurrencyYuan: ImageVector
    get() {
        if (_CurrencyYuan != null) {
            return _CurrencyYuan!!
        }
        _CurrencyYuan = ImageVector.Builder(
            name = "CurrencyYuan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 810f)
                lineTo(450f, 568f)
                lineTo(270f, 568f)
                quadTo(257.25f, 568f, 248.63f, 559.32f)
                quadTo(240f, 550.65f, 240f, 537.82f)
                quadTo(240f, 525f, 248.63f, 516.5f)
                quadTo(257.25f, 508f, 270f, 508f)
                lineTo(447f, 508f)
                lineTo(229f, 166f)
                quadTo(219f, 151f, 227.81f, 135.5f)
                quadTo(236.62f, 120f, 255f, 120f)
                quadTo(263.09f, 120f, 269.71f, 123.68f)
                quadTo(276.32f, 127.37f, 280f, 134f)
                lineTo(480f, 449f)
                lineTo(680f, 134f)
                quadTo(683.71f, 127.37f, 690.38f, 123.68f)
                quadTo(697.05f, 120f, 705.21f, 120f)
                quadTo(723f, 120f, 732f, 135.5f)
                quadTo(741f, 151f, 731f, 166f)
                lineTo(513f, 508f)
                lineTo(690f, 508f)
                quadTo(702.75f, 508f, 711.38f, 516.68f)
                quadTo(720f, 525.35f, 720f, 538.18f)
                quadTo(720f, 551f, 711.38f, 559.5f)
                quadTo(702.75f, 568f, 690f, 568f)
                lineTo(510f, 568f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                close()
            }
        }.build()
        return _CurrencyYuan!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYuan: ImageVector? = null
