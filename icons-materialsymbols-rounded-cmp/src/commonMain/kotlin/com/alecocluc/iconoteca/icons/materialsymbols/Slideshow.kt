package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Slideshow: ImageVector
    get() {
        if (_Slideshow != null) {
            return _Slideshow!!
        }
        _Slideshow = ImageVector.Builder(
            name = "Slideshow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(629f, 493f)
                quadTo(636f, 488.5f, 636f, 480.25f)
                quadTo(636f, 472f, 629f, 467f)
                lineTo(410f, 326f)
                quadTo(402f, 321f, 394.5f, 325.5f)
                quadTo(387f, 330f, 387f, 339f)
                lineTo(387f, 621f)
                quadTo(387f, 630f, 394.5f, 634.5f)
                quadTo(402f, 639f, 410f, 634f)
                lineTo(629f, 493f)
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
        return _Slideshow!!
    }

@Suppress("ObjectPropertyName")
private var _Slideshow: ImageVector? = null
