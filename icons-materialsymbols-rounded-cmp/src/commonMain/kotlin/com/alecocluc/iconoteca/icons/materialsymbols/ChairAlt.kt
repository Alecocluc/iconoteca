package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChairAlt: ImageVector
    get() {
        if (_ChairAlt != null) {
            return _ChairAlt!!
        }
        _ChairAlt = ImageVector.Builder(
            name = "ChairAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 810f)
                lineTo(200f, 532f)
                quadTo(200f, 506f, 217f, 489f)
                quadTo(234f, 472f, 260f, 472f)
                lineTo(320f, 472f)
                lineTo(320f, 382f)
                lineTo(260f, 382f)
                quadTo(234f, 382f, 217f, 365f)
                quadTo(200f, 348f, 200f, 322f)
                lineTo(200f, 180f)
                quadTo(200f, 154f, 217f, 137f)
                quadTo(234f, 120f, 260f, 120f)
                lineTo(700f, 120f)
                quadTo(726f, 120f, 743f, 137f)
                quadTo(760f, 154f, 760f, 180f)
                lineTo(760f, 322f)
                quadTo(760f, 348f, 743f, 365f)
                quadTo(726f, 382f, 700f, 382f)
                lineTo(640f, 382f)
                lineTo(640f, 472f)
                lineTo(700f, 472f)
                quadTo(726f, 472f, 743f, 489f)
                quadTo(760f, 506f, 760f, 532f)
                lineTo(760f, 810f)
                quadTo(760f, 822.75f, 751.32f, 831.37f)
                quadTo(742.65f, 840f, 729.82f, 840f)
                quadTo(717f, 840f, 708.5f, 831.37f)
                quadTo(700f, 822.75f, 700f, 810f)
                lineTo(700f, 718f)
                lineTo(260f, 718f)
                lineTo(260f, 810f)
                quadTo(260f, 822.75f, 251.32f, 831.37f)
                quadTo(242.65f, 840f, 229.82f, 840f)
                quadTo(217f, 840f, 208.5f, 831.37f)
                quadTo(200f, 822.75f, 200f, 810f)
                close()
                moveTo(260f, 322f)
                lineTo(700f, 322f)
                lineTo(700f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 322f)
                close()
                moveTo(380f, 472f)
                lineTo(580f, 472f)
                lineTo(580f, 382f)
                lineTo(380f, 382f)
                lineTo(380f, 472f)
                close()
                moveTo(260f, 658f)
                lineTo(700f, 658f)
                lineTo(700f, 532f)
                lineTo(260f, 532f)
                lineTo(260f, 658f)
                close()
                moveTo(260f, 322f)
                lineTo(260f, 180f)
                lineTo(260f, 322f)
                close()
                moveTo(260f, 658f)
                lineTo(260f, 532f)
                lineTo(260f, 658f)
                close()
            }
        }.build()
        return _ChairAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ChairAlt: ImageVector? = null
