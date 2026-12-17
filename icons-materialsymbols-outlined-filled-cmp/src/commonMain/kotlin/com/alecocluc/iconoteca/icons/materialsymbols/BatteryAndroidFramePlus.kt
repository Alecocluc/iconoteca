package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidFramePlus: ImageVector
    get() {
        if (_BatteryAndroidFramePlus != null) {
            return _BatteryAndroidFramePlus!!
        }
        _BatteryAndroidFramePlus = ImageVector.Builder(
            name = "BatteryAndroidFramePlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 720f)
                quadTo(91.75f, 720f, 65.88f, 694.12f)
                quadTo(40f, 668.25f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292.5f, 65.88f, 266.25f)
                quadTo(91.75f, 240f, 130f, 240f)
                lineTo(670f, 240f)
                lineTo(670f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 309f)
                quadTo(100f, 318f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(670f, 660f)
                lineTo(670f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(730f, 630f)
                lineTo(730f, 510f)
                lineTo(610f, 510f)
                lineTo(610f, 450f)
                lineTo(730f, 450f)
                lineTo(730f, 330f)
                lineTo(790f, 330f)
                lineTo(790f, 450f)
                lineTo(910f, 450f)
                lineTo(910f, 510f)
                lineTo(790f, 510f)
                lineTo(790f, 630f)
                lineTo(730f, 630f)
                close()
                moveTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(550f, 330f)
                lineTo(550f, 630f)
                lineTo(130f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFramePlus!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFramePlus: ImageVector? = null
