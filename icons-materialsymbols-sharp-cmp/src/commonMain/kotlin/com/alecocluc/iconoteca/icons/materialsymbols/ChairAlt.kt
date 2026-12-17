package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ChairAlt: ImageVector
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
                moveTo(200f, 840f)
                lineTo(200f, 472f)
                lineTo(320f, 472f)
                lineTo(320f, 382f)
                lineTo(200f, 382f)
                lineTo(200f, 120f)
                lineTo(760f, 120f)
                lineTo(760f, 382f)
                lineTo(640f, 382f)
                lineTo(640f, 472f)
                lineTo(760f, 472f)
                lineTo(760f, 840f)
                lineTo(700f, 840f)
                lineTo(700f, 718f)
                lineTo(260f, 718f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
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
