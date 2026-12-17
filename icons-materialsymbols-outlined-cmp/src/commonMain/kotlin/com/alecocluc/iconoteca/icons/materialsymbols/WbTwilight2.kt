package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WbTwilight2: ImageVector
    get() {
        if (_WbTwilight2 != null) {
            return _WbTwilight2!!
        }
        _WbTwilight2 = ImageVector.Builder(
            name = "WbTwilight2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 790f)
                lineTo(80f, 730f)
                lineTo(880f, 730f)
                lineTo(880f, 790f)
                lineTo(80f, 790f)
                close()
                moveTo(268f, 580f)
                lineTo(692f, 580f)
                quadTo(673f, 509f, 615f, 464.5f)
                quadTo(557f, 420f, 480f, 420f)
                quadTo(403f, 420f, 345f, 464.5f)
                quadTo(287f, 509f, 268f, 580f)
                close()
                moveTo(200f, 640f)
                quadTo(200f, 523f, 281.5f, 441.5f)
                quadTo(363f, 360f, 480f, 360f)
                quadTo(597f, 360f, 678.5f, 441.5f)
                quadTo(760f, 523f, 760f, 640f)
                lineTo(200f, 640f)
                close()
                moveTo(480f, 580f)
                close()
            }
        }.build()
        return _WbTwilight2!!
    }

@Suppress("ObjectPropertyName")
private var _WbTwilight2: ImageVector? = null
