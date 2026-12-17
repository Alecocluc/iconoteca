package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Thunderstorm: ImageVector
    get() {
        if (_Thunderstorm != null) {
            return _Thunderstorm!!
        }
        _Thunderstorm = ImageVector.Builder(
            name = "Thunderstorm",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 224f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(38.6f, 0f)
                lineToRelative(124.1f, -111f)
                curveToRelative(12.2f, -10.9f, 28f, -17f, 44.4f, -17f)
                curveToRelative(44.6f, 0f, 76.5f, 43f, 63.7f, 85.7f)
                lineTo(354.1f, 320f)
                lineTo(416f, 320f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                reflectiveCurveToRelative(-43f, -96f, -96f, -96f)
                curveToRelative(-0.5f, 0f, -1.1f, 0f, -1.6f, 0f)
                curveToRelative(1.1f, -5.2f, 1.6f, -10.5f, 1.6f, -16f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                curveToRelative(-24.3f, 0f, -46.1f, 10.9f, -60.8f, 28f)
                curveToRelative(-18.7f, -35.7f, -56.1f, -60f, -99.2f, -60f)
                curveToRelative(-61.9f, 0f, -112f, 50.1f, -112f, 112f)
                curveToRelative(0f, 7.1f, 0.7f, 14.1f, 1.9f, 20.8f)
                curveToRelative(-38.3f, 12.6f, -65.9f, 48.7f, -65.9f, 91.2f)
                close()
                moveTo(160.6f, 400f)
                lineToRelative(61.8f, 0f)
                lineToRelative(-31.2f, 104.1f)
                curveToRelative(-3.6f, 11.9f, 5.3f, 23.9f, 17.8f, 23.9f)
                curveToRelative(4.6f, 0f, 9f, -1.7f, 12.4f, -4.7f)
                lineTo(362.5f, 396.9f)
                curveToRelative(3.5f, -3.1f, 5.5f, -7.6f, 5.5f, -12.4f)
                curveToRelative(0f, -9.2f, -7.4f, -16.6f, -16.6f, -16.6f)
                lineToRelative(-61.8f, 0f)
                lineToRelative(31.2f, -104.1f)
                curveToRelative(3.6f, -11.9f, -5.3f, -23.9f, -17.8f, -23.9f)
                curveToRelative(-4.6f, 0f, -9f, 1.7f, -12.4f, 4.7f)
                lineTo(149.5f, 371.1f)
                curveToRelative(-3.5f, 3.1f, -5.5f, 7.6f, -5.5f, 12.4f)
                curveToRelative(0f, 9.2f, 7.4f, 16.6f, 16.6f, 16.6f)
                close()
            }
        }.build()
        return _Thunderstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Thunderstorm: ImageVector? = null
