package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalCellularAlt: ImageVector
    get() {
        if (_SignalCellularAlt != null) {
            return _SignalCellularAlt!!
        }
        _SignalCellularAlt = ImageVector.Builder(
            name = "SignalCellularAlt",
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
                moveTo(450f, 800f)
                lineTo(450f, 360f)
                lineTo(550f, 360f)
                lineTo(550f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(700f, 800f)
                lineTo(700f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 800f)
                lineTo(700f, 800f)
                close()
            }
        }.build()
        return _SignalCellularAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAlt: ImageVector? = null
