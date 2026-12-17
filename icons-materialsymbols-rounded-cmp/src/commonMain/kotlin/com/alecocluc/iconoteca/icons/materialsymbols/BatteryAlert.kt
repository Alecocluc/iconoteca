package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryAlert: ImageVector
    get() {
        if (_BatteryAlert != null) {
            return _BatteryAlert!!
        }
        _BatteryAlert = ImageVector.Builder(
            name = "BatteryAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                lineTo(680f, 850f)
                quadTo(680f, 862.75f, 671.38f, 871.37f)
                quadTo(662.75f, 880f, 650f, 880f)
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
                moveTo(501.5f, 548.37f)
                quadTo(510f, 539.75f, 510f, 527f)
                lineTo(510f, 347f)
                quadTo(510f, 334.25f, 501.32f, 325.62f)
                quadTo(492.65f, 317f, 479.82f, 317f)
                quadTo(467f, 317f, 458.5f, 325.62f)
                quadTo(450f, 334.25f, 450f, 347f)
                lineTo(450f, 527f)
                quadTo(450f, 539.75f, 458.68f, 548.37f)
                quadTo(467.35f, 557f, 480.18f, 557f)
                quadTo(493f, 557f, 501.5f, 548.37f)
                close()
                moveTo(480.5f, 707f)
                quadTo(493f, 707f, 501.5f, 698f)
                quadTo(510f, 689f, 510f, 676.5f)
                quadTo(510f, 664f, 501.38f, 655.5f)
                quadTo(492.75f, 647f, 480f, 647f)
                quadTo(468f, 647f, 459f, 655.62f)
                quadTo(450f, 664.25f, 450f, 677f)
                quadTo(450f, 689f, 459f, 698f)
                quadTo(468f, 707f, 480.5f, 707f)
                close()
            }
        }.build()
        return _BatteryAlert!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAlert: ImageVector? = null
