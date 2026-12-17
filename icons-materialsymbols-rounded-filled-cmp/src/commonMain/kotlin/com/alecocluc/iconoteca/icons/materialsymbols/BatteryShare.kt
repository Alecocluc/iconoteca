package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryShare: ImageVector
    get() {
        if (_BatteryShare != null) {
            return _BatteryShare!!
        }
        _BatteryShare = ImageVector.Builder(
            name = "BatteryShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(429.5f, 670f)
                quadTo(417f, 670f, 408.5f, 661.37f)
                quadTo(400f, 652.75f, 400f, 640f)
                lineTo(400f, 550f)
                quadTo(400f, 525.25f, 417.25f, 507.62f)
                quadTo(434.5f, 490f, 460f, 490f)
                lineTo(680f, 490f)
                lineTo(628f, 438f)
                quadTo(620f, 428.93f, 620f, 416.47f)
                quadTo(620f, 404f, 628.25f, 395.87f)
                quadTo(637.25f, 387f, 649.63f, 387f)
                quadTo(662f, 387f, 671f, 396f)
                lineTo(774f, 499f)
                quadTo(783f, 508.07f, 783f, 520.53f)
                quadTo(783f, 533f, 774f, 542f)
                lineTo(671f, 645f)
                quadTo(661.93f, 654f, 649.47f, 654f)
                quadTo(637f, 654f, 628f, 645f)
                quadTo(619f, 636f, 619f, 623.5f)
                quadTo(619f, 611f, 628f, 602f)
                lineTo(681f, 550f)
                lineTo(460f, 550f)
                lineTo(460f, 641f)
                quadTo(460f, 653f, 451f, 661.5f)
                quadTo(442f, 670f, 429.5f, 670f)
                close()
                moveTo(310f, 880f)
                quadTo(297.25f, 880f, 288.63f, 871.37f)
                quadTo(280f, 862.75f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161.25f, 288.63f, 152.62f)
                quadTo(297.25f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 110f)
                quadTo(400f, 97.25f, 408.63f, 88.62f)
                quadTo(417.25f, 80f, 430f, 80f)
                lineTo(530f, 80f)
                quadTo(542.75f, 80f, 551.38f, 88.62f)
                quadTo(560f, 97.25f, 560f, 110f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(662.75f, 144f, 671.38f, 152.62f)
                quadTo(680f, 161.25f, 680f, 174f)
                lineTo(680f, 284f)
                quadTo(680f, 296.75f, 671.32f, 305.37f)
                quadTo(662.65f, 314f, 649.82f, 314f)
                quadTo(637f, 314f, 628.5f, 305.37f)
                quadTo(620f, 296.75f, 620f, 284f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 756f)
                quadTo(620f, 743.25f, 628.68f, 734.62f)
                quadTo(637.35f, 726f, 650.18f, 726f)
                quadTo(663f, 726f, 671.5f, 734.62f)
                quadTo(680f, 743.25f, 680f, 756f)
                lineTo(680f, 850f)
                quadTo(680f, 862.75f, 671.38f, 871.37f)
                quadTo(662.75f, 880f, 650f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryShare: ImageVector? = null
