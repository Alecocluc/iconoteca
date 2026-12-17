package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryPlus: ImageVector
    get() {
        if (_BatteryPlus != null) {
            return _BatteryPlus!!
        }
        _BatteryPlus = ImageVector.Builder(
            name = "BatteryPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(655f, 755f)
                lineTo(565f, 755f)
                quadTo(552.25f, 755f, 543.63f, 746.32f)
                quadTo(535f, 737.65f, 535f, 724.82f)
                quadTo(535f, 712f, 543.63f, 703.5f)
                quadTo(552.25f, 695f, 565f, 695f)
                lineTo(655f, 695f)
                lineTo(655f, 605f)
                quadTo(655f, 592.25f, 663.68f, 583.62f)
                quadTo(672.35f, 575f, 685.18f, 575f)
                quadTo(698f, 575f, 706.5f, 583.62f)
                quadTo(715f, 592.25f, 715f, 605f)
                lineTo(715f, 695f)
                lineTo(810f, 695f)
                quadTo(822.75f, 695f, 831.38f, 703.68f)
                quadTo(840f, 712.35f, 840f, 725.18f)
                quadTo(840f, 738f, 831.38f, 746.5f)
                quadTo(822.75f, 755f, 810f, 755f)
                lineTo(715f, 755f)
                lineTo(715f, 850f)
                quadTo(715f, 862.75f, 706.32f, 871.37f)
                quadTo(697.65f, 880f, 684.82f, 880f)
                quadTo(672f, 880f, 663.5f, 871.37f)
                quadTo(655f, 862.75f, 655f, 850f)
                lineTo(655f, 755f)
                close()
                moveTo(340f, 820f)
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
                lineTo(680f, 472f)
                quadTo(680f, 484.75f, 671.32f, 493.37f)
                quadTo(662.65f, 502f, 649.82f, 502f)
                quadTo(637f, 502f, 628.5f, 493.37f)
                quadTo(620f, 484.75f, 620f, 472f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(509f, 820f)
                quadTo(521.75f, 820f, 530.38f, 828.68f)
                quadTo(539f, 837.35f, 539f, 850.18f)
                quadTo(539f, 863f, 530.38f, 871.5f)
                quadTo(521.75f, 880f, 509f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryPlus!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryPlus: ImageVector? = null
