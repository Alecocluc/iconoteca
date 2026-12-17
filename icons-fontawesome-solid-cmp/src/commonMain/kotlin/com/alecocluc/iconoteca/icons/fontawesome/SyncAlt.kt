package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SyncAlt: ImageVector
    get() {
        if (_SyncAlt != null) {
            return _SyncAlt!!
        }
        _SyncAlt = ImageVector.Builder(
            name = "SyncAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480.1f, 192f)
                lineToRelative(7.9f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -9.7f, -5.8f, -18.5f, -14.8f, -22.2f)
                reflectiveCurveTo(477.9f, 0.2f, 471f, 7f)
                lineTo(419.3f, 58.8f)
                curveTo(375f, 22.1f, 318f, 0f, 256f, 0f)
                curveTo(127f, 0f, 20.3f, 95.4f, 2.6f, 219.5f)
                curveTo(0.1f, 237f, 12.2f, 253.2f, 29.7f, 255.7f)
                reflectiveCurveToRelative(33.7f, -9.7f, 36.2f, -27.1f)
                curveTo(79.2f, 135.5f, 159.3f, 64f, 256f, 64f)
                curveTo(300.4f, 64f, 341.2f, 79f, 373.7f, 104.3f)
                lineTo(327f, 151f)
                curveToRelative(-6.9f, 6.9f, -8.9f, 17.2f, -5.2f, 26.2f)
                reflectiveCurveTo(334.3f, 192f, 344f, 192f)
                lineToRelative(136.1f, 0f)
                close()
                moveToRelative(29.4f, 100.5f)
                curveToRelative(2.5f, -17.5f, -9.7f, -33.7f, -27.1f, -36.2f)
                reflectiveCurveToRelative(-33.7f, 9.7f, -36.2f, 27.1f)
                curveToRelative(-13.3f, 93f, -93.4f, 164.5f, -190.1f, 164.5f)
                curveToRelative(-44.4f, 0f, -85.2f, -15f, -117.7f, -40.3f)
                lineTo(185f, 361f)
                curveToRelative(6.9f, -6.9f, 8.9f, -17.2f, 5.2f, -26.2f)
                reflectiveCurveTo(177.7f, 320f, 168f, 320f)
                lineTo(24f, 320f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineTo(0f, 488f)
                curveToRelative(0f, 9.7f, 5.8f, 18.5f, 14.8f, 22.2f)
                reflectiveCurveTo(34.1f, 511.8f, 41f, 505f)
                lineToRelative(51.8f, -51.8f)
                curveTo(137f, 489.9f, 194f, 512f, 256f, 512f)
                curveTo(385f, 512f, 491.7f, 416.6f, 509.4f, 292.5f)
                close()
            }
        }.build()
        return _SyncAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SyncAlt: ImageVector? = null
