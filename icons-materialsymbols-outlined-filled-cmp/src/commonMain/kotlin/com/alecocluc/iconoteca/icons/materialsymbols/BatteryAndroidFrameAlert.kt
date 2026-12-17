package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidFrameAlert: ImageVector
    get() {
        if (_BatteryAndroidFrameAlert != null) {
            return _BatteryAndroidFrameAlert!!
        }
        _BatteryAndroidFrameAlert = ImageVector.Builder(
            name = "BatteryAndroidFrameAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(810f, 530f)
                lineTo(810f, 290f)
                lineTo(870f, 290f)
                lineTo(870f, 530f)
                lineTo(810f, 530f)
                close()
                moveTo(130f, 720f)
                quadTo(92.5f, 720f, 66.25f, 693.75f)
                quadTo(40f, 667.5f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292.5f, 66.25f, 266.25f)
                quadTo(92.5f, 240f, 130f, 240f)
                lineTo(750f, 240f)
                lineTo(750f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(755f, 660f)
                quadTo(764f, 686f, 787.5f, 703f)
                quadTo(811f, 720f, 840f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(750f, 330f)
                lineTo(750f, 630f)
                lineTo(130f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameAlert!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameAlert: ImageVector? = null
