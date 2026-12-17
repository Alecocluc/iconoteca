package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WaterBottleLarge: ImageVector
    get() {
        if (_WaterBottleLarge != null) {
            return _WaterBottleLarge!!
        }
        _WaterBottleLarge = ImageVector.Builder(
            name = "WaterBottleLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 880f)
                lineTo(200f, 640f)
                lineTo(280f, 640f)
                lineTo(280f, 440f)
                lineTo(200f, 440f)
                lineTo(200f, 200f)
                lineTo(410f, 200f)
                lineTo(410f, 140f)
                lineTo(360f, 140f)
                lineTo(360f, 80f)
                lineTo(600f, 80f)
                lineTo(600f, 140f)
                lineTo(550f, 140f)
                lineTo(550f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 440f)
                lineTo(680f, 440f)
                lineTo(680f, 640f)
                lineTo(760f, 640f)
                lineTo(760f, 880f)
                lineTo(200f, 880f)
                close()
            }
        }.build()
        return _WaterBottleLarge!!
    }

@Suppress("ObjectPropertyName")
private var _WaterBottleLarge: ImageVector? = null
