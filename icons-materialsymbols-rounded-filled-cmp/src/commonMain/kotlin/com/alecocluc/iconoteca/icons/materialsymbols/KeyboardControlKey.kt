package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardControlKey: ImageVector
    get() {
        if (_KeyboardControlKey != null) {
            return _KeyboardControlKey!!
        }
        _KeyboardControlKey = ImageVector.Builder(
            name = "KeyboardControlKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 285f)
                lineTo(263f, 501f)
                quadTo(254f, 510f, 242f, 510f)
                quadTo(230f, 510f, 221f, 501f)
                quadTo(212f, 492f, 212f, 480f)
                quadTo(212f, 468f, 221f, 459f)
                lineTo(459f, 221f)
                quadTo(468f, 212f, 480f, 212f)
                quadTo(492f, 212f, 501f, 221f)
                lineTo(739f, 459f)
                quadTo(748f, 468f, 748f, 480f)
                quadTo(748f, 492f, 739f, 501f)
                quadTo(730f, 510f, 718f, 510f)
                quadTo(706f, 510f, 697f, 501f)
                lineTo(480f, 285f)
                close()
            }
        }.build()
        return _KeyboardControlKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardControlKey: ImageVector? = null
