package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Wallpaper: ImageVector
    get() {
        if (_Wallpaper != null) {
            return _Wallpaper!!
        }
        _Wallpaper = ImageVector.Builder(
            name = "Wallpaper",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(237f, 692f)
                lineTo(355f, 540f)
                lineTo(448f, 667f)
                lineTo(580f, 496f)
                lineTo(727f, 692f)
                lineTo(237f, 692f)
                close()
                moveTo(120f, 450f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 450f)
                lineTo(120f, 450f)
                close()
                moveTo(780f, 450f)
                lineTo(780f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 450f)
                lineTo(780f, 450f)
                close()
                moveTo(585.5f, 374.5f)
                quadTo(570f, 359f, 570f, 336f)
                quadTo(570f, 313f, 585.5f, 297.5f)
                quadTo(601f, 282f, 624f, 282f)
                quadTo(647f, 282f, 662.5f, 297.5f)
                quadTo(678f, 313f, 678f, 336f)
                quadTo(678f, 359f, 662.5f, 374.5f)
                quadTo(647f, 390f, 624f, 390f)
                quadTo(601f, 390f, 585.5f, 374.5f)
                close()
            }
        }.build()
        return _Wallpaper!!
    }

@Suppress("ObjectPropertyName")
private var _Wallpaper: ImageVector? = null
