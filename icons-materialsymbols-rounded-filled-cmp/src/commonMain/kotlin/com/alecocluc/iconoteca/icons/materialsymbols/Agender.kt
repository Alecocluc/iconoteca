package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Agender: ImageVector
    get() {
        if (_Agender != null) {
            return _Agender!!
        }
        _Agender = ImageVector.Builder(
            name = "Agender",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(380f, 840f, 310f, 770f)
                quadTo(240f, 700f, 240f, 600f)
                quadTo(240f, 507f, 300.5f, 440f)
                quadTo(361f, 373f, 450f, 362f)
                lineTo(450f, 150f)
                quadTo(450f, 137f, 458.5f, 128.5f)
                quadTo(467f, 120f, 480f, 120f)
                quadTo(493f, 120f, 501.5f, 128.5f)
                quadTo(510f, 137f, 510f, 150f)
                lineTo(510f, 362f)
                quadTo(600f, 373f, 660f, 440f)
                quadTo(720f, 507f, 720f, 600f)
                quadTo(720f, 700f, 650f, 770f)
                quadTo(580f, 840f, 480f, 840f)
                close()
                moveTo(480f, 780f)
                quadTo(548f, 780f, 597f, 737f)
                quadTo(646f, 694f, 657f, 630f)
                lineTo(303f, 630f)
                quadTo(314f, 694f, 363.5f, 737f)
                quadTo(413f, 780f, 480f, 780f)
                close()
                moveTo(302f, 570f)
                lineTo(658f, 570f)
                quadTo(647f, 505f, 597.5f, 462.5f)
                quadTo(548f, 420f, 480f, 420f)
                quadTo(413f, 420f, 363f, 462.5f)
                quadTo(313f, 505f, 302f, 570f)
                close()
            }
        }.build()
        return _Agender!!
    }

@Suppress("ObjectPropertyName")
private var _Agender: ImageVector? = null
