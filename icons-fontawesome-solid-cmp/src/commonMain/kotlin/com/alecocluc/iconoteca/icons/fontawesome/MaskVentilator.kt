package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MaskVentilator: ImageVector
    get() {
        if (_MaskVentilator != null) {
            return _MaskVentilator!!
        }
        _MaskVentilator = ImageVector.Builder(
            name = "MaskVentilator",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152.2f, 192f)
                curveToRelative(-15.4f, 38.3f, -24.2f, 77.2f, -24.2f, 108.8f)
                curveToRelative(0f, 13.3f, 1.5f, 26.2f, 4.4f, 38.7f)
                lineToRelative(-17f, -3.4f)
                curveToRelative(-29.9f, -6f, -51.4f, -32.2f, -51.4f, -62.8f)
                lineToRelative(0f, -81.3f)
                lineToRelative(88.2f, 0f)
                close()
                moveToRelative(32.9f, -64f)
                lineTo(64f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 81.3f)
                curveToRelative(0f, 61f, 43.1f, 113.5f, 102.9f, 125.5f)
                lineToRelative(66.3f, 13.3f)
                curveToRelative(18.7f, 22.1f, 42.9f, 40f, 70.8f, 51.8f)
                lineToRelative(0f, -87.8f)
                curveToRelative(-10.1f, -14.2f, -16f, -31.3f, -16f, -49.7f)
                curveToRelative(0f, -49.5f, 43f, -134.4f, 96f, -134.4f)
                curveToRelative(52.5f, 0f, 96f, 84.9f, 96f, 134.4f)
                curveToRelative(0f, 18.4f, -5.9f, 35.4f, -16f, 49.6f)
                lineToRelative(0f, 87.7f)
                curveToRelative(27.6f, -11.8f, 51.7f, -29.6f, 70.4f, -51.6f)
                lineToRelative(66.7f, -13.3f)
                curveToRelative(59.8f, -12f, 102.9f, -64.5f, 102.9f, -125.5f)
                lineToRelative(0f, -81.3f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-121.5f, 0f)
                curveToRelative(-34.8f, -54.2f, -82.5f, -96f, -134.5f, -96f)
                curveToRelative(-52.6f, 0f, -100.2f, 41.8f, -134.9f, 96f)
                close()
                moveToRelative(302.5f, 64f)
                lineToRelative(88.4f, 0f)
                lineToRelative(0f, 81.3f)
                curveToRelative(0f, 30.5f, -21.5f, 56.8f, -51.4f, 62.8f)
                lineToRelative(-17f, 3.4f)
                curveToRelative(2.9f, -12.4f, 4.5f, -25.4f, 4.5f, -38.7f)
                curveToRelative(0f, -31.6f, -8.9f, -70.5f, -24.4f, -108.8f)
                close()
                moveTo(288f, 320f)
                lineToRelative(0f, 192f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                close()
            }
        }.build()
        return _MaskVentilator!!
    }

@Suppress("ObjectPropertyName")
private var _MaskVentilator: ImageVector? = null
