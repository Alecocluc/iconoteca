package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Explicit: ImageVector
    get() {
        if (_Explicit != null) {
            return _Explicit!!
        }
        _Explicit = ImageVector.Builder(
            name = "Explicit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(426f, 620f)
                lineTo(426f, 514f)
                lineTo(563f, 514f)
                quadTo(576f, 514f, 584.5f, 505.5f)
                quadTo(593f, 497f, 593f, 484f)
                quadTo(593f, 471f, 584.5f, 462.5f)
                quadTo(576f, 454f, 563f, 454f)
                lineTo(426f, 454f)
                lineTo(426f, 347f)
                lineTo(563f, 347f)
                quadTo(576f, 347f, 584.5f, 338.5f)
                quadTo(593f, 330f, 593f, 317f)
                quadTo(593f, 304f, 584.5f, 295.5f)
                quadTo(576f, 287f, 563f, 287f)
                lineTo(396f, 287f)
                quadTo(383f, 287f, 374.5f, 295.5f)
                quadTo(366f, 304f, 366f, 317f)
                lineTo(366f, 650f)
                quadTo(366f, 663f, 374.5f, 671.5f)
                quadTo(383f, 680f, 396f, 680f)
                lineTo(563f, 680f)
                quadTo(576f, 680f, 584.5f, 671.5f)
                quadTo(593f, 663f, 593f, 650f)
                quadTo(593f, 637f, 584.5f, 628.5f)
                quadTo(576f, 620f, 563f, 620f)
                lineTo(426f, 620f)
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
        return _Explicit!!
    }

@Suppress("ObjectPropertyName")
private var _Explicit: ImageVector? = null
