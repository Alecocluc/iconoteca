package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MobileVibrate: ImageVector
    get() {
        if (_MobileVibrate != null) {
            return _MobileVibrate!!
        }
        _MobileVibrate = ImageVector.Builder(
            name = "MobileVibrate",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-192f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineTo(384f, 0f)
                close()
                moveTo(248f, 416f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                close()
                moveTo(48.8f, 133.4f)
                curveToRelative(9.4f, -7.7f, 23.3f, -7.1f, 32.1f, 1.7f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-31f, 31f)
                lineToRelative(25.4f, 25.4f)
                lineToRelative(2.9f, 3.2f)
                curveToRelative(6.3f, 7.7f, 9.8f, 17.4f, 9.8f, 27.4f)
                curveToRelative(0f, 11.5f, -4.6f, 22.5f, -12.7f, 30.6f)
                lineToRelative(-25.4f, 25.4f)
                lineToRelative(31f, 31f)
                lineToRelative(1.7f, 1.8f)
                curveToRelative(7.7f, 9.4f, 7.1f, 23.3f, -1.7f, 32.1f)
                reflectiveCurveToRelative(-22.7f, 9.3f, -32.1f, 1.7f)
                lineTo(47f, 377f)
                lineTo(12.7f, 342.6f)
                curveTo(5.6f, 335.5f, 1.2f, 326.2f, 0.2f, 316.3f)
                lineTo(0f, 312f)
                lineTo(0.2f, 307.7f)
                curveToRelative(1f, -9.9f, 5.4f, -19.2f, 12.5f, -26.3f)
                lineTo(38.1f, 256f)
                lineTo(12.7f, 230.6f)
                curveTo(5.6f, 223.5f, 1.2f, 214.2f, 0.2f, 204.3f)
                lineTo(0f, 200f)
                lineTo(0.2f, 195.7f)
                curveToRelative(1f, -9.9f, 5.4f, -19.2f, 12.5f, -26.3f)
                lineTo(47f, 135f)
                lineTo(48.8f, 133.4f)
                close()
                moveTo(495f, 135f)
                curveToRelative(8.8f, -8.8f, 22.7f, -9.3f, 32.1f, -1.7f)
                lineToRelative(1.8f, 1.7f)
                lineToRelative(34.3f, 34.3f)
                curveToRelative(7.1f, 7.1f, 11.5f, 16.4f, 12.5f, 26.3f)
                lineToRelative(0.2f, 4.3f)
                lineToRelative(-0.2f, 4.3f)
                curveToRelative(-1f, 9.9f, -5.4f, 19.2f, -12.5f, 26.3f)
                lineToRelative(-25.4f, 25.4f)
                lineToRelative(25.4f, 25.4f)
                curveToRelative(7.1f, 7.1f, 11.5f, 16.4f, 12.5f, 26.3f)
                lineToRelative(0.2f, 4.3f)
                lineToRelative(-0.2f, 4.3f)
                curveToRelative(-1f, 9.9f, -5.4f, 19.2f, -12.5f, 26.3f)
                lineToRelative(-34.3f, 34.3f)
                lineToRelative(-1.8f, 1.7f)
                curveToRelative(-9.4f, 7.7f, -23.3f, 7.1f, -32.1f, -1.7f)
                reflectiveCurveToRelative(-9.3f, -22.7f, -1.7f, -32.1f)
                lineToRelative(1.7f, -1.8f)
                lineToRelative(31f, -31f)
                lineToRelative(-25.4f, -25.4f)
                curveToRelative(-8.1f, -8.1f, -12.7f, -19.1f, -12.7f, -30.6f)
                curveToRelative(0f, -10f, 3.5f, -19.7f, 9.8f, -27.4f)
                lineToRelative(2.9f, -3.2f)
                lineToRelative(25.4f, -25.4f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                close()
            }
        }.build()
        return _MobileVibrate!!
    }

@Suppress("ObjectPropertyName")
private var _MobileVibrate: ImageVector? = null
