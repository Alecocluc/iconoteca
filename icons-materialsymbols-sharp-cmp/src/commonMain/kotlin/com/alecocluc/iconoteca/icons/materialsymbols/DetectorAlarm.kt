package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DetectorAlarm: ImageVector
    get() {
        if (_DetectorAlarm != null) {
            return _DetectorAlarm!!
        }
        _DetectorAlarm = ImageVector.Builder(
            name = "DetectorAlarm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 640f)
                lineTo(510f, 640f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(777f, 725f)
                lineTo(636f, 584f)
                lineTo(678f, 541f)
                lineTo(819f, 683f)
                lineTo(777f, 725f)
                close()
                moveTo(183f, 725f)
                lineTo(141f, 683f)
                lineTo(282f, 541f)
                lineTo(325f, 584f)
                lineTo(183f, 725f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(780f, 240f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(301f, 300f)
                lineTo(319f, 360f)
                lineTo(641f, 360f)
                lineTo(659f, 300f)
                lineTo(301f, 300f)
                close()
                moveTo(275f, 420f)
                lineTo(237f, 300f)
                lineTo(120f, 300f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 300f)
                lineTo(723f, 300f)
                lineTo(679f, 420f)
                lineTo(275f, 420f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 240f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _DetectorAlarm!!
    }

@Suppress("ObjectPropertyName")
private var _DetectorAlarm: ImageVector? = null
