package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidFrameFull: ImageVector
    get() {
        if (_BatteryAndroidFrameFull != null) {
            return _BatteryAndroidFrameFull!!
        }
        _BatteryAndroidFrameFull = ImageVector.Builder(
            name = "BatteryAndroidFrameFull",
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
                lineTo(750f, 330f)
                lineTo(750f, 630f)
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
        return _BatteryAndroidFrameFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameFull: ImageVector? = null
