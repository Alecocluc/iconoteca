package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PenSize5: ImageVector
    get() {
        if (_PenSize5 != null) {
            return _PenSize5!!
        }
        _PenSize5 = ImageVector.Builder(
            name = "PenSize5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 639.88f)
                quadTo(210f, 594f, 242f, 562f)
                lineTo(562f, 242f)
                quadTo(594.15f, 210f, 640.07f, 210f)
                quadTo(686f, 210f, 718f, 242.12f)
                quadTo(750f, 274.24f, 750f, 320.12f)
                quadTo(750f, 366f, 718f, 398f)
                lineTo(398f, 718f)
                quadTo(365.85f, 750f, 319.93f, 750f)
                quadTo(274f, 750f, 242f, 717.88f)
                quadTo(210f, 685.76f, 210f, 639.88f)
                close()
            }
        }.build()
        return _PenSize5!!
    }

@Suppress("ObjectPropertyName")
private var _PenSize5: ImageVector? = null
