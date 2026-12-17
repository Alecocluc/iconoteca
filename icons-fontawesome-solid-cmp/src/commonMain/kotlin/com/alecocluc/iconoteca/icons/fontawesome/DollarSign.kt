package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DollarSign: ImageVector
    get() {
        if (_DollarSign != null) {
            return _DollarSign!!
        }
        _DollarSign = ImageVector.Builder(
            name = "DollarSign",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(56f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-114.9f, 0f)
                curveToRelative(-24.9f, 0f, -45.1f, 20.2f, -45.1f, 45.1f)
                curveToRelative(0f, 22.5f, 16.5f, 41.5f, 38.7f, 44.7f)
                lineToRelative(91.6f, 13.1f)
                curveToRelative(53.8f, 7.7f, 93.7f, 53.7f, 93.7f, 108f)
                curveToRelative(0f, 60.3f, -48.9f, 109.1f, -109.1f, 109.1f)
                lineToRelative(-10.9f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(-72f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(130.9f, 0f)
                curveToRelative(24.9f, 0f, 45.1f, -20.2f, 45.1f, -45.1f)
                curveToRelative(0f, -22.5f, -16.5f, -41.5f, -38.7f, -44.7f)
                lineToRelative(-91.6f, -13.1f)
                curveTo(55.9f, 273.5f, 16f, 227.4f, 16f, 173.1f)
                curveTo(16f, 112.9f, 64.9f, 64f, 125.1f, 64f)
                lineToRelative(10.9f, 0f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _DollarSign!!
    }

@Suppress("ObjectPropertyName")
private var _DollarSign: ImageVector? = null
