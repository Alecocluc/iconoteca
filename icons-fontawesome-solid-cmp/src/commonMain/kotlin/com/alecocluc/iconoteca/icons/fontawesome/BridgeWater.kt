package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BridgeWater: ImageVector
    get() {
        if (_BridgeWater != null) {
            return _BridgeWater!!
        }
        _BridgeWater = ImageVector.Builder(
            name = "BridgeWater",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                lineToRelative(512f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(-37.6f, 9.4f, -64f, 43.2f, -64f, 82f)
                lineToRelative(0f, 76.4f)
                curveToRelative(-21f, -9.7f, -43.5f, -14.5f, -66f, -14.4f)
                curveToRelative(-10f, 0.1f, -20.1f, 1.1f, -30f, 3.1f)
                lineToRelative(0f, -35.1f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                lineToRelative(0f, 32.7f)
                curveToRelative(-5.3f, -0.5f, -10.7f, -0.8f, -16f, -0.7f)
                curveToRelative(-27.7f, 0.2f, -55.4f, 7.8f, -80f, 23f)
                lineToRelative(0f, -85f)
                curveToRelative(0f, -38.8f, -26.4f, -72.6f, -64f, -82f)
                lineTo(64f, 64f)
                close()
                moveTo(403.4f, 444.1f)
                curveTo(379.1f, 462.3f, 351.1f, 480f, 320f, 480f)
                reflectiveCurveToRelative(-59.1f, -17.7f, -83.4f, -35.9f)
                curveToRelative(-21.3f, -16.1f, -49.9f, -16.1f, -71.2f, 0f)
                curveToRelative(-23.8f, 17.9f, -54.1f, 35.5f, -88.1f, 35.3f)
                curveToRelative(-20.4f, -0.1f, -40.7f, -6.7f, -59.8f, -21.1f)
                curveToRelative(-10.6f, -8f, -12.7f, -23f, -4.7f, -33.6f)
                reflectiveCurveToRelative(23f, -12.7f, 33.6f, -4.7f)
                curveToRelative(11.3f, 8.5f, 21.6f, 11.4f, 31.2f, 11.5f)
                curveToRelative(17.6f, 0.1f, 37.3f, -9.4f, 58.9f, -25.7f)
                curveToRelative(38.4f, -29f, 90.5f, -29f, 129f, 0f)
                curveToRelative(24f, 18.1f, 40.7f, 26.3f, 54.5f, 26.3f)
                reflectiveCurveToRelative(30.5f, -8.2f, 54.5f, -26.3f)
                curveToRelative(38.4f, -29f, 90.5f, -29f, 129f, 0f)
                curveToRelative(16.9f, 12.7f, 32.9f, 21.5f, 47.8f, 24.6f)
                curveToRelative(13.7f, 2.8f, 27.4f, 0.9f, 42.3f, -10.3f)
                curveToRelative(10.6f, -8f, 25.6f, -5.9f, 33.6f, 4.7f)
                reflectiveCurveToRelative(5.9f, 25.6f, -4.7f, 33.6f)
                curveToRelative(-26.4f, 19.9f, -54.2f, 24.4f, -80.7f, 19.1f)
                curveToRelative(-25.3f, -5.1f, -48.1f, -18.9f, -67.2f, -33.3f)
                curveToRelative(-21.3f, -16.1f, -49.9f, -16.1f, -71.2f, 0f)
                close()
            }
        }.build()
        return _BridgeWater!!
    }

@Suppress("ObjectPropertyName")
private var _BridgeWater: ImageVector? = null
