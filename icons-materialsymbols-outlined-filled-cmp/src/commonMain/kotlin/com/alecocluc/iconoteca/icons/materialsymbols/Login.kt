package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Login: ImageVector
    get() {
        if (_Login != null) {
            return _Login!!
        }
        _Login = ImageVector.Builder(
            name = "Login",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 840f)
                lineTo(481f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(481f, 180f)
                lineTo(481f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(481f, 840f)
                close()
                moveTo(426f, 655f)
                lineTo(383f, 612f)
                lineTo(485f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(483f, 450f)
                lineTo(381f, 348f)
                lineTo(424f, 305f)
                lineTo(600f, 481f)
                lineTo(426f, 655f)
                close()
            }
        }.build()
        return _Login!!
    }

@Suppress("ObjectPropertyName")
private var _Login: ImageVector? = null
