package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Php: ImageVector
    get() {
        if (_Php != null) {
            return _Php!!
        }
        _Php = ImageVector.Builder(
            name = "Php",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(272f, 360f)
                quadTo(292f, 360f, 306f, 374f)
                quadTo(320f, 388f, 320f, 408f)
                lineTo(320f, 472f)
                quadTo(320f, 492f, 306f, 506f)
                quadTo(292f, 520f, 272f, 520f)
                lineTo(168f, 520f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(378f, 600f)
                lineTo(378f, 360f)
                lineTo(426f, 360f)
                lineTo(426f, 449f)
                lineTo(534f, 449f)
                lineTo(534f, 360f)
                lineTo(582f, 360f)
                lineTo(582f, 600f)
                lineTo(534f, 600f)
                lineTo(534f, 497f)
                lineTo(426f, 497f)
                lineTo(426f, 600f)
                lineTo(378f, 600f)
                close()
                moveTo(660f, 600f)
                lineTo(660f, 360f)
                lineTo(812f, 360f)
                quadTo(832f, 360f, 846f, 374f)
                quadTo(860f, 388f, 860f, 408f)
                lineTo(860f, 472f)
                quadTo(860f, 492f, 846f, 506f)
                quadTo(832f, 520f, 812f, 520f)
                lineTo(708f, 520f)
                lineTo(708f, 600f)
                lineTo(660f, 600f)
                close()
                moveTo(168f, 472f)
                lineTo(272f, 472f)
                lineTo(272f, 408f)
                lineTo(168f, 408f)
                lineTo(168f, 472f)
                close()
                moveTo(708f, 472f)
                lineTo(812f, 472f)
                lineTo(812f, 408f)
                lineTo(708f, 408f)
                lineTo(708f, 472f)
                close()
            }
        }.build()
        return _Php!!
    }

@Suppress("ObjectPropertyName")
private var _Php: ImageVector? = null
