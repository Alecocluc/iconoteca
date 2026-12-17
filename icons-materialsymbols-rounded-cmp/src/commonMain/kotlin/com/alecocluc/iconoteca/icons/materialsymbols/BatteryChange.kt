package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryChange: ImageVector
    get() {
        if (_BatteryChange != null) {
            return _BatteryChange!!
        }
        _BatteryChange = ImageVector.Builder(
            name = "BatteryChange",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 880f)
                quadTo(297f, 880f, 288.5f, 871.5f)
                quadTo(280f, 863f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161f, 288.5f, 152.5f)
                quadTo(297f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 110f)
                quadTo(400f, 97f, 408.5f, 88.5f)
                quadTo(417f, 80f, 430f, 80f)
                lineTo(530f, 80f)
                quadTo(543f, 80f, 551.5f, 88.5f)
                quadTo(560f, 97f, 560f, 110f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(663f, 144f, 671.5f, 152.5f)
                quadTo(680f, 161f, 680f, 174f)
                lineTo(680f, 850f)
                quadTo(680f, 863f, 671.5f, 871.5f)
                quadTo(663f, 880f, 650f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                close()
                moveTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(340f, 820f)
                close()
                moveTo(410f, 581f)
                quadTo(410f, 601f, 418f, 620.5f)
                quadTo(426f, 640f, 440f, 654f)
                lineTo(449f, 663f)
                quadTo(458f, 672f, 470f, 672f)
                quadTo(482f, 672f, 491f, 663f)
                quadTo(500f, 654f, 500f, 641.5f)
                quadTo(500f, 629f, 491f, 620f)
                lineTo(482f, 611f)
                quadTo(476f, 605f, 473f, 597.5f)
                quadTo(470f, 590f, 470f, 582f)
                quadTo(470f, 574f, 473f, 566f)
                quadTo(476f, 558f, 482f, 552f)
                lineTo(520f, 514f)
                quadTo(534f, 500f, 542f, 481.5f)
                quadTo(550f, 463f, 550f, 443f)
                quadTo(550f, 423f, 542f, 403.5f)
                quadTo(534f, 384f, 520f, 370f)
                lineTo(510f, 360f)
                quadTo(501f, 351f, 489f, 351.5f)
                quadTo(477f, 352f, 468f, 361f)
                quadTo(459f, 370f, 459f, 382f)
                quadTo(459f, 394f, 468f, 403f)
                lineTo(477f, 412f)
                quadTo(483f, 418f, 486.5f, 426f)
                quadTo(490f, 434f, 490f, 442f)
                quadTo(490f, 450f, 486.5f, 457.5f)
                quadTo(483f, 465f, 477f, 471f)
                lineTo(440f, 509f)
                quadTo(426f, 523f, 418f, 542f)
                quadTo(410f, 561f, 410f, 581f)
                close()
            }
        }.build()
        return _BatteryChange!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChange: ImageVector? = null
