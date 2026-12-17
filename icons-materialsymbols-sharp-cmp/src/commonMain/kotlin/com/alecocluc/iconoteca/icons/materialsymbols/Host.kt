package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Host: ImageVector
    get() {
        if (_Host != null) {
            return _Host!!
        }
        _Host = ImageVector.Builder(
            name = "Host",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 120f)
                lineTo(440f, 120f)
                lineTo(440f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(520f, 840f)
                lineTo(520f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 840f)
                lineTo(520f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(380f, 780f)
                lineTo(380f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 780f)
                close()
                moveTo(580f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 180f)
                lineTo(580f, 180f)
                lineTo(580f, 780f)
                close()
                moveTo(200f, 593f)
                lineTo(320f, 593f)
                lineTo(320f, 533f)
                lineTo(200f, 533f)
                lineTo(200f, 593f)
                close()
                moveTo(640f, 593f)
                lineTo(760f, 593f)
                lineTo(760f, 533f)
                lineTo(640f, 533f)
                lineTo(640f, 593f)
                close()
                moveTo(200f, 469f)
                lineTo(320f, 469f)
                lineTo(320f, 409f)
                lineTo(200f, 409f)
                lineTo(200f, 469f)
                close()
                moveTo(640f, 469f)
                lineTo(760f, 469f)
                lineTo(760f, 409f)
                lineTo(640f, 409f)
                lineTo(640f, 469f)
                close()
                moveTo(200f, 345f)
                lineTo(320f, 345f)
                lineTo(320f, 285f)
                lineTo(200f, 285f)
                lineTo(200f, 345f)
                close()
                moveTo(640f, 345f)
                lineTo(760f, 345f)
                lineTo(760f, 285f)
                lineTo(640f, 285f)
                lineTo(640f, 345f)
                close()
                moveTo(140f, 780f)
                lineTo(380f, 780f)
                lineTo(140f, 780f)
                close()
                moveTo(580f, 780f)
                lineTo(820f, 780f)
                lineTo(580f, 780f)
                close()
            }
        }.build()
        return _Host!!
    }

@Suppress("ObjectPropertyName")
private var _Host: ImageVector? = null
