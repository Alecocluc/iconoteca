package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalCellularAlt1Bar: ImageVector
    get() {
        if (_SignalCellularAlt1Bar != null) {
            return _SignalCellularAlt1Bar!!
        }
        _SignalCellularAlt1Bar = ImageVector.Builder(
            name = "SignalCellularAlt1Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 800f)
                lineTo(200f, 560f)
                lineTo(300f, 560f)
                lineTo(300f, 800f)
                lineTo(200f, 800f)
                close()
            }
        }.build()
        return _SignalCellularAlt1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAlt1Bar: ImageVector? = null
