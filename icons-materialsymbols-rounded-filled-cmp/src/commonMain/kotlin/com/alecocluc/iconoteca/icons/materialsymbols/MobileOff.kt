package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MobileOff: ImageVector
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
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 187f)
                lineTo(760f, 755f)
                lineTo(760f, 860f)
                quadTo(760f, 885f, 742.5f, 902.5f)
                quadTo(725f, 920f, 700f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(760f, 100f)
                lineTo(760f, 250f)
                quadTo(778f, 253f, 790f, 267f)
                quadTo(802f, 281f, 802f, 299f)
                lineTo(802f, 373f)
                quadTo(802f, 392f, 790f, 406f)
                quadTo(778f, 420f, 760f, 423f)
                lineTo(760f, 591f)
                quadTo(760f, 611f, 741.5f, 618.5f)
                quadTo(723f, 626f, 709f, 612f)
                lineTo(211f, 111f)
                quadTo(206f, 106f, 203.5f, 100f)
                quadTo(201f, 94f, 201f, 88f)
                quadTo(201f, 71f, 217f, 55.5f)
                quadTo(233f, 40f, 260f, 40f)
                lineTo(700f, 40f)
                quadTo(725f, 40f, 742.5f, 57.5f)
                quadTo(760f, 75f, 760f, 100f)
                close()
            }
        }.build()
        return _MobileOff!!
    }

@Suppress("ObjectPropertyName")
private var _MobileOff: ImageVector? = null
