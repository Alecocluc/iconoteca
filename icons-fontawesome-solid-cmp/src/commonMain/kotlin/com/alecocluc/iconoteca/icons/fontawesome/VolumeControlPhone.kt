package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VolumeControlPhone: ImageVector
    get() {
        if (_VolumeControlPhone != null) {
            return _VolumeControlPhone!!
        }
        _VolumeControlPhone = ImageVector.Builder(
            name = "VolumeControlPhone",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344f, -32f)
                curveToRelative(128.1f, 0f, 232f, 103.9f, 232f, 232f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -101.6f, -82.4f, -184f, -184f, -184f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(8f, 192f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveTo(320f, 88f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                curveToRelative(75.1f, 0f, 136f, 60.9f, 136f, 136f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -48.6f, -39.4f, -88f, -88f, -88f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveTo(144.1f, 1.4f)
                curveToRelative(19.7f, -5.4f, 40.3f, 4.7f, 48.1f, 23.5f)
                lineToRelative(40.5f, 97.3f)
                curveToRelative(6.9f, 16.5f, 2.1f, 35.6f, -11.8f, 47f)
                lineToRelative(-44.1f, 36.1f)
                curveToRelative(32.5f, 71.6f, 89f, 130f, 159.3f, 164.9f)
                lineTo(374.7f, 323f)
                curveToRelative(11.3f, -13.9f, 30.4f, -18.6f, 47f, -11.8f)
                lineTo(519f, 351.8f)
                curveToRelative(18.8f, 7.8f, 28.9f, 28.4f, 23.5f, 48.1f)
                lineToRelative(-1.5f, 5.5f)
                curveTo(523.4f, 470.1f, 460.9f, 525.3f, 384.6f, 509.2f)
                curveTo(209.6f, 472.1f, 71.9f, 334.4f, 34.8f, 159.4f)
                curveTo(18.7f, 83.1f, 73.9f, 20.6f, 138.5f, 2.9f)
                lineToRelative(5.5f, -1.5f)
                close()
            }
        }.build()
        return _VolumeControlPhone!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeControlPhone: ImageVector? = null
