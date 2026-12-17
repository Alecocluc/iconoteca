package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WatchOff: ImageVector
    get() {
        if (_WatchOff != null) {
            return _WatchOff!!
        }
        _WatchOff = ImageVector.Builder(
            name = "WatchOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(809f, 904f)
                lineTo(635f, 730f)
                lineTo(594f, 880f)
                lineTo(366f, 880f)
                lineTo(319f, 709f)
                quadTo(262f, 674f, 231f, 613f)
                quadTo(200f, 552f, 200f, 480f)
                quadTo(200f, 444f, 209.5f, 405f)
                quadTo(219f, 366f, 239f, 334f)
                lineTo(57f, 152f)
                lineTo(98f, 111f)
                lineTo(850f, 863f)
                lineTo(809f, 904f)
                close()
                moveTo(480f, 700f)
                quadTo(508f, 700f, 533f, 694f)
                quadTo(558f, 688f, 581f, 676f)
                lineTo(284f, 379f)
                quadTo(272f, 403f, 266f, 428f)
                quadTo(260f, 453f, 260f, 480f)
                quadTo(260f, 572f, 324f, 636f)
                quadTo(388f, 700f, 480f, 700f)
                close()
                moveTo(712f, 640f)
                lineTo(668f, 596f)
                quadTo(682f, 573f, 691f, 544f)
                quadTo(700f, 515f, 700f, 480f)
                quadTo(700f, 388f, 636f, 324f)
                quadTo(572f, 260f, 480f, 260f)
                quadTo(445f, 260f, 416f, 269f)
                quadTo(387f, 278f, 364f, 292f)
                lineTo(320f, 248f)
                lineTo(366f, 80f)
                lineTo(594f, 80f)
                lineTo(641f, 251f)
                quadTo(698f, 286f, 729f, 347f)
                quadTo(760f, 408f, 760f, 480f)
                quadTo(760f, 522f, 747.5f, 565f)
                quadTo(735f, 608f, 712f, 640f)
                close()
            }
        }.build()
        return _WatchOff!!
    }

@Suppress("ObjectPropertyName")
private var _WatchOff: ImageVector? = null
