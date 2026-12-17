package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BadgeCriticalBattery: ImageVector
    get() {
        if (_BadgeCriticalBattery != null) {
            return _BadgeCriticalBattery!!
        }
        _BadgeCriticalBattery = ImageVector.Builder(
            name = "BadgeCriticalBattery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 680f)
                quadTo(161.25f, 680f, 152.63f, 671.37f)
                quadTo(144f, 662.75f, 144f, 650f)
                lineTo(144f, 560f)
                lineTo(110f, 560f)
                quadTo(97.25f, 560f, 88.63f, 551.37f)
                quadTo(80f, 542.75f, 80f, 530f)
                lineTo(80f, 430f)
                quadTo(80f, 417.25f, 88.63f, 408.62f)
                quadTo(97.25f, 400f, 110f, 400f)
                lineTo(144f, 400f)
                lineTo(144f, 310f)
                quadTo(144f, 297.25f, 152.63f, 288.62f)
                quadTo(161.25f, 280f, 174f, 280f)
                lineTo(850f, 280f)
                quadTo(862.75f, 280f, 871.38f, 288.62f)
                quadTo(880f, 297.25f, 880f, 310f)
                lineTo(880f, 650f)
                quadTo(880f, 662.75f, 871.38f, 671.37f)
                quadTo(862.75f, 680f, 850f, 680f)
                lineTo(174f, 680f)
                close()
                moveTo(204f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 340f)
                lineTo(204f, 340f)
                lineTo(204f, 620f)
                close()
            }
        }.build()
        return _BadgeCriticalBattery!!
    }

@Suppress("ObjectPropertyName")
private var _BadgeCriticalBattery: ImageVector? = null
