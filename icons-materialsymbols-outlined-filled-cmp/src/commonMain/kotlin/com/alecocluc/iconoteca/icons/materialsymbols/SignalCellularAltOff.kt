package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalCellularAltOff: ImageVector
    get() {
        if (_SignalCellularAltOff != null) {
            return _SignalCellularAltOff!!
        }
        _SignalCellularAltOff = ImageVector.Builder(
            name = "SignalCellularAltOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(550f, 636f)
                lineTo(550f, 800f)
                lineTo(450f, 800f)
                lineTo(450f, 536f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(800f, 714f)
                lineTo(700f, 614f)
                lineTo(700f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 714f)
                close()
                moveTo(200f, 800f)
                lineTo(200f, 560f)
                lineTo(300f, 560f)
                lineTo(300f, 800f)
                lineTo(200f, 800f)
                close()
            }
        }.build()
        return _SignalCellularAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAltOff: ImageVector? = null
