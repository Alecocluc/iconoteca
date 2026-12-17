package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Dropdown: ImageVector
    get() {
        if (_Dropdown != null) {
            return _Dropdown!!
        }
        _Dropdown = ImageVector.Builder(
            name = "Dropdown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501f, 489f)
                lineTo(691f, 489f)
                quadTo(703.75f, 489f, 712.38f, 480.37f)
                quadTo(721f, 471.75f, 721f, 459f)
                lineTo(721f, 269f)
                quadTo(721f, 256.25f, 712.38f, 247.62f)
                quadTo(703.75f, 239f, 691f, 239f)
                lineTo(501f, 239f)
                quadTo(488.25f, 239f, 479.63f, 247.62f)
                quadTo(471f, 256.25f, 471f, 269f)
                lineTo(471f, 459f)
                quadTo(471f, 471.75f, 479.63f, 480.37f)
                quadTo(488.25f, 489f, 501f, 489f)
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
        return _Dropdown!!
    }

@Suppress("ObjectPropertyName")
private var _Dropdown: ImageVector? = null
