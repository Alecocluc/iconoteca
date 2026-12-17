package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidFramePlus: ImageVector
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
                moveTo(40f, 720f)
                lineTo(40f, 240f)
                lineTo(670f, 240f)
                lineTo(670f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                lineTo(670f, 660f)
                lineTo(670f, 720f)
                lineTo(40f, 720f)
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
