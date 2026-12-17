package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GaugeSimpleHigh: ImageVector
    get() {
        if (_GaugeSimpleHigh != null) {
            return _GaugeSimpleHigh!!
        }
        _GaugeSimpleHigh = ImageVector.Builder(
            name = "GaugeSimpleHigh",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(320f, 96f)
                curveToRelative(0f, -16.2f, -6f, -31.1f, -16f, -42.3f)
                lineToRelative(69.5f, -138.9f)
                curveToRelative(5.9f, -11.9f, 1.1f, -26.3f, -10.7f, -32.2f)
                reflectiveCurveToRelative(-26.3f, -1.1f, -32.2f, 10.7f)
                lineTo(261.1f, 288.2f)
                curveToRelative(-1.7f, -0.1f, -3.4f, -0.2f, -5.1f, -0.2f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                reflectiveCurveToRelative(28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                close()
            }
        }.build()
        return _GaugeSimpleHigh!!
    }

@Suppress("ObjectPropertyName")
private var _GaugeSimpleHigh: ImageVector? = null
