package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ThermostatCarbon: ImageVector
    get() {
        if (_ThermostatCarbon != null) {
            return _ThermostatCarbon!!
        }
        _ThermostatCarbon = ImageVector.Builder(
            name = "ThermostatCarbon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 910f)
                lineTo(50f, 480f)
                lineTo(480f, 50f)
                lineTo(910f, 480f)
                lineTo(480f, 910f)
                close()
                moveTo(480f, 824f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(136f, 480f)
                lineTo(480f, 824f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ThermostatCarbon!!
    }

@Suppress("ObjectPropertyName")
private var _ThermostatCarbon: ImageVector? = null
