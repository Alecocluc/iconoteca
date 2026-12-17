package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HeatPumpBalance: ImageVector
    get() {
        if (_HeatPumpBalance != null) {
            return _HeatPumpBalance!!
        }
        _HeatPumpBalance = ImageVector.Builder(
            name = "HeatPumpBalance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 264f)
                lineTo(220f, 264f)
                lineTo(220f, 674f)
                lineTo(325f, 674f)
                lineTo(325f, 264f)
                lineTo(550f, 264f)
                lineTo(550f, 674f)
                lineTo(655f, 674f)
                lineTo(655f, 224f)
                lineTo(845f, 224f)
                lineTo(788f, 167f)
                lineTo(830f, 124f)
                lineTo(960f, 254f)
                lineTo(830f, 383f)
                lineTo(788f, 340f)
                lineTo(846f, 284f)
                lineTo(715f, 284f)
                lineTo(715f, 734f)
                lineTo(490f, 734f)
                lineTo(490f, 324f)
                lineTo(385f, 324f)
                lineTo(385f, 734f)
                lineTo(160f, 734f)
                lineTo(160f, 264f)
                close()
                moveTo(40f, 864f)
                lineTo(40f, 469f)
                lineTo(920f, 469f)
                lineTo(920f, 864f)
                lineTo(40f, 864f)
                close()
                moveTo(100f, 804f)
                lineTo(860f, 804f)
                lineTo(860f, 529f)
                lineTo(100f, 529f)
                lineTo(100f, 804f)
                close()
                moveTo(860f, 529f)
                lineTo(100f, 529f)
                lineTo(860f, 529f)
                close()
            }
        }.build()
        return _HeatPumpBalance!!
    }

@Suppress("ObjectPropertyName")
private var _HeatPumpBalance: ImageVector? = null
