package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardArrowUp: ImageVector
    get() {
        if (_KeyboardArrowUp != null) {
            return _KeyboardArrowUp!!
        }
        _KeyboardArrowUp = ImageVector.Builder(
            name = "KeyboardArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 406f)
                lineTo(283f, 603f)
                lineTo(240f, 560f)
                lineTo(480f, 320f)
                lineTo(720f, 560f)
                lineTo(677f, 603f)
                lineTo(480f, 406f)
                close()
            }
        }.build()
        return _KeyboardArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowUp: ImageVector? = null
