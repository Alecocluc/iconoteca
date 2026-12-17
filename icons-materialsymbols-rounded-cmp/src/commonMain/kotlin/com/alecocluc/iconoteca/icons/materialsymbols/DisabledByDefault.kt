package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DisabledByDefault: ImageVector
    get() {
        if (_DisabledByDefault != null) {
            return _DisabledByDefault!!
        }
        _DisabledByDefault = ImageVector.Builder(
            name = "DisabledByDefault",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 522f)
                lineTo(603f, 645f)
                quadTo(612f, 654f, 624f, 654f)
                quadTo(636f, 654f, 645f, 645f)
                quadTo(654f, 636f, 654f, 624f)
                quadTo(654f, 612f, 645f, 603f)
                lineTo(522f, 480f)
                lineTo(645f, 357f)
                quadTo(654f, 348f, 654f, 336f)
                quadTo(654f, 324f, 645f, 315f)
                quadTo(636f, 306f, 624f, 306f)
                quadTo(612f, 306f, 603f, 315f)
                lineTo(480f, 438f)
                lineTo(357f, 315f)
                quadTo(348f, 306f, 336f, 306f)
                quadTo(324f, 306f, 315f, 315f)
                quadTo(306f, 324f, 306f, 336f)
                quadTo(306f, 348f, 315f, 357f)
                lineTo(438f, 480f)
                lineTo(315f, 603f)
                quadTo(306f, 612f, 306f, 624f)
                quadTo(306f, 636f, 315f, 645f)
                quadTo(324f, 654f, 336f, 654f)
                quadTo(348f, 654f, 357f, 645f)
                lineTo(480f, 522f)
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
        return _DisabledByDefault!!
    }

@Suppress("ObjectPropertyName")
private var _DisabledByDefault: ImageVector? = null
