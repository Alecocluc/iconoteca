package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineEndCircle: ImageVector
    get() {
        if (_LineEndCircle != null) {
            return _LineEndCircle!!
        }
        _LineEndCircle = ImageVector.Builder(
            name = "LineEndCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 720f)
                quadTo(548f, 720f, 480.5f, 659.5f)
                quadTo(413f, 599f, 402f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(402f, 450f)
                quadTo(413f, 361f, 480.5f, 300.5f)
                quadTo(548f, 240f, 640f, 240f)
                quadTo(740f, 240f, 810f, 310f)
                quadTo(880f, 380f, 880f, 480f)
                quadTo(880f, 580f, 810f, 650f)
                quadTo(740f, 720f, 640f, 720f)
                close()
            }
        }.build()
        return _LineEndCircle!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndCircle: ImageVector? = null
