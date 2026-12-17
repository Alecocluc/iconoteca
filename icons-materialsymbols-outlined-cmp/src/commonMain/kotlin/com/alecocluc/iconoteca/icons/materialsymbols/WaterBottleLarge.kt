package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WaterBottleLarge: ImageVector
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
                moveTo(260f, 820f)
                lineTo(700f, 820f)
                lineTo(700f, 700f)
                lineTo(620f, 700f)
                lineTo(620f, 440f)
                lineTo(540f, 440f)
                lineTo(540f, 380f)
                lineTo(700f, 380f)
                lineTo(700f, 260f)
                lineTo(260f, 260f)
                lineTo(260f, 380f)
                lineTo(340f, 380f)
                lineTo(340f, 640f)
                lineTo(420f, 640f)
                lineTo(420f, 700f)
                lineTo(260f, 700f)
                lineTo(260f, 820f)
                close()
                moveTo(260f, 880f)
                quadTo(235.25f, 880f, 217.63f, 862.37f)
                quadTo(200f, 844.75f, 200f, 820f)
                lineTo(200f, 700f)
                quadTo(200f, 675.25f, 217.63f, 657.62f)
                quadTo(235.25f, 640f, 260f, 640f)
                lineTo(280f, 640f)
                lineTo(280f, 440f)
                lineTo(260f, 440f)
                quadTo(235.25f, 440f, 217.63f, 422.37f)
                quadTo(200f, 404.75f, 200f, 380f)
                lineTo(200f, 260f)
                quadTo(200f, 235.25f, 217.63f, 217.62f)
                quadTo(235.25f, 200f, 260f, 200f)
                lineTo(410f, 200f)
                lineTo(410f, 140f)
                lineTo(360f, 140f)
                lineTo(360f, 80f)
                lineTo(600f, 80f)
                lineTo(600f, 140f)
                lineTo(550f, 140f)
                lineTo(550f, 200f)
                lineTo(700f, 200f)
                quadTo(724.75f, 200f, 742.38f, 217.62f)
                quadTo(760f, 235.25f, 760f, 260f)
                lineTo(760f, 380f)
                quadTo(760f, 404.75f, 742.38f, 422.37f)
                quadTo(724.75f, 440f, 700f, 440f)
                lineTo(680f, 440f)
                lineTo(680f, 640f)
                lineTo(700f, 640f)
                quadTo(724.75f, 640f, 742.38f, 657.62f)
                quadTo(760f, 675.25f, 760f, 700f)
                lineTo(760f, 820f)
                quadTo(760f, 844.75f, 742.38f, 862.37f)
                quadTo(724.75f, 880f, 700f, 880f)
                lineTo(260f, 880f)
                close()
                moveTo(480f, 540f)
                close()
            }
        }.build()
        return _WaterBottleLarge!!
    }

@Suppress("ObjectPropertyName")
private var _WaterBottleLarge: ImageVector? = null
