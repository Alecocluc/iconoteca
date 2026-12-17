package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.OutboxAlt: ImageVector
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
                quadTo(659f, 496.7f, 659f, 477.85f)
                quadTo(659f, 459f, 642f, 451f)
                lineTo(288f, 278f)
                quadTo(273f, 270f, 259f, 278.75f)
                quadTo(245f, 287.5f, 245f, 305f)
                lineTo(245f, 651f)
                quadTo(245f, 668.5f, 259f, 677.25f)
                quadTo(273f, 686f, 288f, 678f)
                lineTo(642f, 505f)
                close()
                moveTo(305f, 609f)
                lineTo(305f, 535f)
                lineTo(437f, 478f)
                lineTo(305f, 421f)
                lineTo(305f, 347f)
                lineTo(588f, 478f)
                lineTo(305f, 609f)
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _OutboxAlt!!
    }

@Suppress("ObjectPropertyName")
private var _OutboxAlt: ImageVector? = null
