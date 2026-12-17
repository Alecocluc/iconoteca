package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileOff: ImageVector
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
                moveTo(850f, 932f)
                lineTo(28f, 96f)
                lineTo(70f, 54f)
                lineTo(893f, 890f)
                lineTo(850f, 932f)
                close()
                moveTo(760f, 664f)
                lineTo(700f, 603f)
                lineTo(700f, 100f)
                lineTo(200f, 100f)
                lineTo(200f, 40f)
                lineTo(760f, 40f)
                lineTo(760f, 250f)
                lineTo(802f, 250f)
                lineTo(802f, 423f)
                lineTo(760f, 423f)
                lineTo(760f, 664f)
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
                moveTo(200f, 920f)
                lineTo(200f, 186f)
                lineTo(260f, 247f)
                lineTo(260f, 860f)
                lineTo(700f, 860f)
                lineTo(700f, 694f)
                lineTo(760f, 755f)
                lineTo(760f, 920f)
                lineTo(200f, 920f)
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
