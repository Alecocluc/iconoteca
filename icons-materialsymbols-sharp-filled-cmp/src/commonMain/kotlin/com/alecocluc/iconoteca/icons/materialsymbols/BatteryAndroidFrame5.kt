package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidFrame5: ImageVector
    get() {
        if (_BatteryAndroidFrame5 != null) {
            return _BatteryAndroidFrame5!!
        }
        _BatteryAndroidFrame5 = ImageVector.Builder(
            name = "BatteryAndroidFrame5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(510f, 330f)
                lineTo(510f, 630f)
                lineTo(130f, 630f)
                close()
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
            }
        }.build()
        return _BatteryAndroidFrame5!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrame5: ImageVector? = null
