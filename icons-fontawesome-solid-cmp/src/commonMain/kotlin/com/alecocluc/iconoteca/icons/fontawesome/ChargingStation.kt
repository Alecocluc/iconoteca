package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChargingStation: ImageVector
    get() {
        if (_ChargingStation != null) {
            return _ChargingStation!!
        }
        _ChargingStation = ImageVector.Builder(
            name = "ChargingStation",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(64f, 28.7f, 92.7f, 0f, 128f, 0f)
                lineTo(288f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 12f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -127.7f)
                curveToRelative(-32.5f, -10.2f, -56f, -40.5f, -56f, -76.3f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 48f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 48f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 35.8f, -23.5f, 66.1f, -56f, 76.3f)
                lineTo(520f, 380f)
                curveToRelative(0f, 37.6f, -30.4f, 68f, -68f, 68f)
                reflectiveCurveToRelative(-68f, -30.4f, -68f, -68f)
                lineToRelative(0f, -12f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(0f, 129.4f)
                curveToRelative(9.3f, 3.3f, 16f, 12.2f, 16f, 22.6f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineTo(72f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -10.5f, 6.7f, -19.3f, 16f, -22.6f)
                lineTo(64f, 64f)
                close()
                moveToRelative(82.7f, 125.7f)
                lineToRelative(39f, 0f)
                lineToRelative(-20.9f, 66.9f)
                curveToRelative(-2.4f, 7.6f, 3.3f, 15.4f, 11.3f, 15.4f)
                curveToRelative(2.9f, 0f, 5.6f, -1f, 7.8f, -2.9f)
                lineToRelative(94.6f, -82f)
                curveToRelative(3.1f, -2.7f, 4.9f, -6.6f, 4.9f, -10.7f)
                curveToRelative(0f, -7.8f, -6.3f, -14.1f, -14.1f, -14.1f)
                lineToRelative(-39f, 0f)
                lineToRelative(20.9f, -66.9f)
                curveToRelative(2.4f, -7.6f, -3.3f, -15.4f, -11.3f, -15.4f)
                curveToRelative(-2.9f, 0f, -5.6f, 1f, -7.8f, 2.9f)
                lineToRelative(-94.6f, 82f)
                curveToRelative(-3.1f, 2.7f, -4.9f, 6.6f, -4.9f, 10.7f)
                curveToRelative(0f, 7.8f, 6.3f, 14.1f, 14.1f, 14.1f)
                close()
            }
        }.build()
        return _ChargingStation!!
    }

@Suppress("ObjectPropertyName")
private var _ChargingStation: ImageVector? = null
