package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryStatusGood: ImageVector
    get() {
        if (_BatteryStatusGood != null) {
            return _BatteryStatusGood!!
        }
        _BatteryStatusGood = ImageVector.Builder(
            name = "BatteryStatusGood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(638f, 748f)
                lineTo(758f, 628f)
                quadTo(767f, 619f, 779f, 619f)
                quadTo(791f, 619f, 800f, 628.05f)
                quadTo(809f, 637.11f, 809f, 649.55f)
                quadTo(809f, 662f, 800f, 671f)
                lineTo(659f, 812f)
                quadTo(649.93f, 821f, 637.47f, 821f)
                quadTo(625f, 821f, 616f, 812f)
                lineTo(560f, 755f)
                quadTo(551f, 746f, 551f, 734f)
                quadTo(551f, 722f, 560f, 713f)
                quadTo(569f, 704f, 581f, 704f)
                quadTo(593f, 704f, 602f, 713f)
                lineTo(638f, 748f)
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
                lineTo(680f, 487f)
                quadTo(680f, 494.97f, 674.07f, 501.12f)
                quadTo(668.15f, 507.28f, 660f, 508f)
                quadTo(622f, 512f, 589f, 528.03f)
                quadTo(556f, 544.05f, 530.33f, 569.69f)
                quadTo(501f, 599f, 484f, 637.46f)
                quadTo(467f, 675.91f, 467f, 721f)
                quadTo(467f, 756f, 478f, 787.5f)
                quadTo(489f, 819f, 508f, 845f)
                quadTo(516f, 856f, 510.5f, 868f)
                quadTo(505f, 880f, 492f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryStatusGood!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryStatusGood: ImageVector? = null
