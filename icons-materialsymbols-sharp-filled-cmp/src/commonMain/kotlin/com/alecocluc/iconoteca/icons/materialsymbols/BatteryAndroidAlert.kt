package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidAlert: ImageVector
    get() {
        if (_BatteryAndroidAlert != null) {
            return _BatteryAndroidAlert!!
        }
        _BatteryAndroidAlert = ImageVector.Builder(
            name = "BatteryAndroidAlert",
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
                lineTo(750f, 240f)
                lineTo(750f, 630f)
                quadTo(750f, 668f, 776f, 694f)
                quadTo(802f, 720f, 840f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(810f, 530f)
                lineTo(810f, 290f)
                lineTo(870f, 290f)
                lineTo(870f, 530f)
                lineTo(810f, 530f)
                close()
                moveTo(818.5f, 641.32f)
                quadTo(810f, 632.65f, 810f, 619.82f)
                quadTo(810f, 607f, 818.68f, 598.5f)
                quadTo(827.35f, 590f, 840.18f, 590f)
                quadTo(853f, 590f, 861.5f, 598.68f)
                quadTo(870f, 607.35f, 870f, 620.18f)
                quadTo(870f, 633f, 861.32f, 641.5f)
                quadTo(852.65f, 650f, 839.82f, 650f)
                quadTo(827f, 650f, 818.5f, 641.32f)
                close()
            }
        }.build()
        return _BatteryAndroidAlert!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidAlert: ImageVector? = null
