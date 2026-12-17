package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BatteryAndroid0: ImageVector
    get() {
        if (_BatteryAndroid0 != null) {
            return _BatteryAndroid0!!
        }
        _BatteryAndroid0 = ImageVector.Builder(
            name = "BatteryAndroid0",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 720f)
                lineTo(40f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(100f, 660f)
                lineTo(780f, 660f)
                lineTo(780f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
                moveTo(870f, 573f)
                lineTo(870f, 387f)
                lineTo(920f, 387f)
                lineTo(920f, 573f)
                lineTo(870f, 573f)
                close()
                moveTo(100f, 660f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
            }
        }.build()
        return _BatteryAndroid0!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroid0: ImageVector? = null
