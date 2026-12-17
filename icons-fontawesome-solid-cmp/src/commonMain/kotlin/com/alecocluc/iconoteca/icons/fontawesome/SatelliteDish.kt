package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SatelliteDish: ImageVector
    get() {
        if (_SatelliteDish != null) {
            return _SatelliteDish!!
        }
        _SatelliteDish = ImageVector.Builder(
            name = "SatelliteDish",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 0f)
                curveToRelative(154.6f, 0f, 280f, 125.4f, 280f, 280f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -128.1f, -103.9f, -232f, -232f, -232f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveTo(218.7f, 0f, 232f, 0f)
                close()
                moveTo(208f, 120f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                curveToRelative(101.6f, 0f, 184f, 82.4f, 184f, 184f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -75.1f, -60.9f, -136f, -136f, -136f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveTo(26.4f, 142.7f)
                curveToRelative(8.8f, -17.9f, 32.4f, -19.9f, 46.5f, -5.8f)
                lineToRelative(128.5f, 128.5f)
                lineToRelative(32f, -32f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-32f, 32f)
                lineToRelative(128.5f, 128.5f)
                curveToRelative(14.1f, 14.1f, 12f, 37.6f, -5.8f, 46.5f)
                curveToRelative(-34.2f, 16.9f, -72.6f, 26.4f, -113.3f, 26.4f)
                curveToRelative(-141.4f, 0f, -256f, -114.6f, -256f, -256f)
                curveToRelative(0f, -40.7f, 9.5f, -79.2f, 26.4f, -113.3f)
                close()
            }
        }.build()
        return _SatelliteDish!!
    }

@Suppress("ObjectPropertyName")
private var _SatelliteDish: ImageVector? = null
