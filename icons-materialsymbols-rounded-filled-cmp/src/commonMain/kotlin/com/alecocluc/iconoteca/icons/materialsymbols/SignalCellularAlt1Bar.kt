package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SignalCellularAlt1Bar: ImageVector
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
                moveTo(214.5f, 785.42f)
                quadTo(200f, 770.83f, 200f, 750f)
                lineTo(200f, 610f)
                quadTo(200f, 589.17f, 214.62f, 574.58f)
                quadTo(229.24f, 560f, 250.12f, 560f)
                quadTo(271f, 560f, 285.5f, 574.58f)
                quadTo(300f, 589.17f, 300f, 610f)
                lineTo(300f, 750f)
                quadTo(300f, 770.83f, 285.38f, 785.42f)
                quadTo(270.76f, 800f, 249.88f, 800f)
                quadTo(229f, 800f, 214.5f, 785.42f)
                close()
            }
        }.build()
        return _SignalCellularAlt1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAlt1Bar: ImageVector? = null
