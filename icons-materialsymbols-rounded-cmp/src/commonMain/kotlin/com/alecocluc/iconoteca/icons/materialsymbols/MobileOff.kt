package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileOff: ImageVector
    get() {
        if (_MobileOff != null) {
            return _MobileOff!!
        }
        _MobileOff = ImageVector.Builder(
            name = "MobileOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(829f, 911f)
                lineTo(49f, 117f)
                quadTo(41f, 108f, 40.5f, 96f)
                quadTo(40f, 84f, 49f, 75f)
                quadTo(58f, 66f, 70f, 66f)
                quadTo(82f, 66f, 91f, 75f)
                lineTo(872f, 869f)
                quadTo(881f, 878f, 880.5f, 890f)
                quadTo(880f, 902f, 871f, 911f)
                quadTo(862f, 920f, 850f, 920f)
                quadTo(838f, 920f, 829f, 911f)
                close()
                moveTo(260f, 40f)
                lineTo(700f, 40f)
                quadTo(724.75f, 40f, 742.38f, 57.62f)
                quadTo(760f, 75.25f, 760f, 100f)
                lineTo(760f, 250f)
                quadTo(778f, 253f, 790f, 266.95f)
                quadTo(802f, 280.91f, 802f, 298.58f)
                lineTo(802f, 373f)
                quadTo(802f, 392f, 790f, 406f)
                quadTo(778f, 420f, 760f, 423f)
                lineTo(760f, 591f)
                quadTo(760f, 606f, 750.68f, 613.5f)
                quadTo(741.36f, 621f, 730.18f, 621f)
                quadTo(719f, 621f, 709.5f, 613.32f)
                quadTo(700f, 605.63f, 700f, 591f)
                lineTo(700f, 100f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 217.63f, 58f)
                quadTo(235.25f, 40f, 260f, 40f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 186f)
                lineTo(260f, 247f)
                lineTo(260f, 860f)
                lineTo(700f, 860f)
                lineTo(700f, 694f)
                lineTo(760f, 755f)
                lineTo(760f, 860f)
                quadTo(760f, 884.75f, 742.38f, 902.37f)
                quadTo(724.75f, 920f, 700f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(437f, 554f)
                close()
                moveTo(554f, 457f)
                close()
            }
        }.build()
        return _MobileOff!!
    }

@Suppress("ObjectPropertyName")
private var _MobileOff: ImageVector? = null
