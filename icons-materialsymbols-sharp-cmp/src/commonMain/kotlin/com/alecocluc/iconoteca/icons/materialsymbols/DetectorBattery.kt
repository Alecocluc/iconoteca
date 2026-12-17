package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DetectorBattery: ImageVector
    get() {
        if (_DetectorBattery != null) {
            return _DetectorBattery!!
        }
        _DetectorBattery = ImageVector.Builder(
            name = "DetectorBattery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 780f)
                lineTo(720f, 780f)
                lineTo(720f, 620f)
                lineTo(320f, 620f)
                lineTo(320f, 780f)
                close()
                moveTo(180f, 840f)
                lineTo(180f, 560f)
                lineTo(780f, 560f)
                lineTo(780f, 650f)
                lineTo(840f, 650f)
                lineTo(840f, 750f)
                lineTo(780f, 750f)
                lineTo(780f, 840f)
                lineTo(180f, 840f)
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
        return _DetectorBattery!!
    }

@Suppress("ObjectPropertyName")
private var _DetectorBattery: ImageVector? = null
