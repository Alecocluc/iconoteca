package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Explicit: ImageVector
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
                quadTo(575.75f, 514f, 584.38f, 505.32f)
                quadTo(593f, 496.65f, 593f, 483.82f)
                quadTo(593f, 471f, 584.38f, 462.5f)
                quadTo(575.75f, 454f, 563f, 454f)
                lineTo(426f, 454f)
                lineTo(426f, 347f)
                lineTo(563f, 347f)
                quadTo(575.75f, 347f, 584.38f, 338.32f)
                quadTo(593f, 329.65f, 593f, 316.82f)
                quadTo(593f, 304f, 584.38f, 295.5f)
                quadTo(575.75f, 287f, 563f, 287f)
                lineTo(396f, 287f)
                quadTo(383.25f, 287f, 374.63f, 295.62f)
                quadTo(366f, 304.25f, 366f, 317f)
                lineTo(366f, 650f)
                quadTo(366f, 662.75f, 374.63f, 671.37f)
                quadTo(383.25f, 680f, 396f, 680f)
                lineTo(563f, 680f)
                quadTo(575.75f, 680f, 584.38f, 671.32f)
                quadTo(593f, 662.65f, 593f, 649.82f)
                quadTo(593f, 637f, 584.38f, 628.5f)
                quadTo(575.75f, 620f, 563f, 620f)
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
        return _Explicit!!
    }

@Suppress("ObjectPropertyName")
private var _Explicit: ImageVector? = null
