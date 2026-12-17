package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlashlightOn: ImageVector
    get() {
        if (_FlashlightOn != null) {
            return _FlashlightOn!!
        }
        _FlashlightOn = ImageVector.Builder(
            name = "FlashlightOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 196f)
                lineTo(240f, 80f)
                lineTo(720f, 80f)
                lineTo(720f, 196f)
                lineTo(240f, 196f)
                close()
                moveTo(516f, 619.18f)
                quadTo(531f, 604.35f, 531f, 583.18f)
                quadTo(531f, 562f, 516.18f, 547f)
                quadTo(501.35f, 532f, 480.18f, 532f)
                quadTo(459f, 532f, 444f, 546.82f)
                quadTo(429f, 561.65f, 429f, 582.82f)
                quadTo(429f, 604f, 443.82f, 619f)
                quadTo(458.65f, 634f, 479.82f, 634f)
                quadTo(501f, 634f, 516f, 619.18f)
                close()
                moveTo(330f, 880f)
                lineTo(330f, 437f)
                lineTo(240f, 305f)
                lineTo(240f, 256f)
                lineTo(720f, 256f)
                lineTo(720f, 305f)
                lineTo(630f, 437f)
                lineTo(630f, 880f)
                lineTo(330f, 880f)
                close()
            }
        }.build()
        return _FlashlightOn!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOn: ImageVector? = null
