package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleNotch: ImageVector
    get() {
        if (_CircleNotch != null) {
            return _CircleNotch!!
        }
        _CircleNotch = ImageVector.Builder(
            name = "CircleNotch",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.7f, 32.1f)
                curveToRelative(5f, 16.9f, -4.6f, 34.8f, -21.5f, 39.8f)
                curveToRelative(-79.3f, 23.6f, -137.1f, 97.1f, -137.1f, 184.1f)
                curveToRelative(0f, 106f, 86f, 192f, 192f, 192f)
                reflectiveCurveToRelative(192f, -86f, 192f, -192f)
                curveToRelative(0f, -86.9f, -57.8f, -160.4f, -137.1f, -184.1f)
                curveToRelative(-16.9f, -5f, -26.6f, -22.9f, -21.5f, -39.8f)
                reflectiveCurveToRelative(22.9f, -26.6f, 39.8f, -21.5f)
                curveTo(434.9f, 42.1f, 512f, 140f, 512f, 256f)
                curveTo(512f, 397.4f, 397.4f, 512f, 256f, 512f)
                reflectiveCurveTo(0f, 397.4f, 0f, 256f)
                curveToRelative(0f, -116f, 77.1f, -213.9f, 182.9f, -245.4f)
                curveToRelative(16.9f, -5f, 34.8f, 4.6f, 39.8f, 21.5f)
                close()
            }
        }.build()
        return _CircleNotch!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotch: ImageVector? = null
