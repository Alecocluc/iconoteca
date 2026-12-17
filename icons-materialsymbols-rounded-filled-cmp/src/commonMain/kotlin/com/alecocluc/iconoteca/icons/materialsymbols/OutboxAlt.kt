package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OutboxAlt: ImageVector
    get() {
        if (_OutboxAlt != null) {
            return _OutboxAlt!!
        }
        _OutboxAlt = ImageVector.Builder(
            name = "OutboxAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(642f, 505f)
                quadTo(659f, 497f, 659f, 478f)
                quadTo(659f, 459f, 642f, 451f)
                lineTo(288f, 278f)
                quadTo(273f, 270f, 259f, 279f)
                quadTo(245f, 288f, 245f, 305f)
                lineTo(245f, 395f)
                lineTo(437f, 478f)
                lineTo(245f, 561f)
                lineTo(245f, 651f)
                quadTo(245f, 668f, 259f, 677f)
                quadTo(273f, 686f, 288f, 678f)
                lineTo(642f, 505f)
                close()
                moveTo(697f, 478f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _OutboxAlt!!
    }

@Suppress("ObjectPropertyName")
private var _OutboxAlt: ImageVector? = null
