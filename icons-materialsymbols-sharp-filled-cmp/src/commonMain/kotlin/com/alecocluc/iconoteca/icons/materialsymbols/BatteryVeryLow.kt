package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryVeryLow: ImageVector
    get() {
        if (_BatteryVeryLow != null) {
            return _BatteryVeryLow!!
        }
        _BatteryVeryLow = ImageVector.Builder(
            name = "BatteryVeryLow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 680f)
                lineTo(144f, 560f)
                lineTo(80f, 560f)
                lineTo(80f, 400f)
                lineTo(144f, 400f)
                lineTo(144f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(144f, 680f)
                close()
                moveTo(204f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 340f)
                lineTo(204f, 340f)
                lineTo(204f, 620f)
                close()
            }
        }.build()
        return _BatteryVeryLow!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryVeryLow: ImageVector? = null
