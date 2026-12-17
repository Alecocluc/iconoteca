package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleNodes: ImageVector
    get() {
        if (_CircleNodes != null) {
            return _CircleNodes!!
        }
        _CircleNodes = ImageVector.Builder(
            name = "CircleNodes",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(418.4f, 157.9f)
                curveToRelative(35.3f, -8.3f, 61.6f, -40f, 61.6f, -77.9f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                curveToRelative(-43.4f, 0f, -78.7f, 34.5f, -80f, 77.5f)
                lineTo(136.2f, 151.1f)
                curveTo(121.7f, 136.8f, 101.9f, 128f, 80f, 128f)
                curveTo(35.8f, 128f, 0f, 163.8f, 0f, 208f)
                reflectiveCurveToRelative(35.8f, 80f, 80f, 80f)
                curveToRelative(12.2f, 0f, 23.8f, -2.7f, 34.1f, -7.6f)
                lineTo(259.7f, 407.8f)
                curveToRelative(-2.4f, 7.6f, -3.7f, 15.8f, -3.7f, 24.2f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -27.7f, -14f, -52.1f, -35.4f, -66.4f)
                lineToRelative(37.8f, -207.7f)
                close()
                moveTo(156.3f, 232.2f)
                curveToRelative(2.2f, -6.9f, 3.5f, -14.2f, 3.7f, -21.7f)
                lineToRelative(183.8f, -73.5f)
                curveToRelative(3.6f, 3.5f, 7.4f, 6.7f, 11.6f, 9.5f)
                lineTo(317.6f, 354.1f)
                curveToRelative(-5.5f, 1.3f, -10.8f, 3.1f, -15.8f, 5.5f)
                lineTo(156.3f, 232.2f)
                close()
            }
        }.build()
        return _CircleNodes!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNodes: ImageVector? = null
