package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HockeyPuck: ImageVector
    get() {
        if (_HockeyPuck != null) {
            return _HockeyPuck!!
        }
        _HockeyPuck = ImageVector.Builder(
            name = "HockeyPuck",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 256f)
                curveTo(114.6f, 256f, 0f, 213f, 0f, 160f)
                reflectiveCurveToRelative(114.6f, -96f, 256f, -96f)
                reflectiveCurveToRelative(256f, 43f, 256f, 96f)
                reflectiveCurveToRelative(-114.6f, 96f, -256f, 96f)
                close()
                moveTo(0f, 352f)
                lineTo(0f, 242.7f)
                curveToRelative(16.9f, 12.3f, 37f, 22.2f, 58.1f, 30.1f)
                curveToRelative(53f, 19.9f, 123f, 31.2f, 197.9f, 31.2f)
                reflectiveCurveToRelative(144.9f, -11.3f, 197.9f, -31.2f)
                curveToRelative(21.2f, -7.9f, 41.2f, -17.8f, 58.1f, -30.1f)
                lineTo(512f, 352f)
                curveToRelative(0f, 53f, -114.6f, 96f, -256f, 96f)
                reflectiveCurveTo(0f, 405f, 0f, 352f)
                close()
            }
        }.build()
        return _HockeyPuck!!
    }

@Suppress("ObjectPropertyName")
private var _HockeyPuck: ImageVector? = null
