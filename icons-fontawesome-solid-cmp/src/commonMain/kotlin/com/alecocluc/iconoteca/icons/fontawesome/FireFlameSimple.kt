package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FireFlameSimple: ImageVector
    get() {
        if (_FireFlameSimple != null) {
            return _FireFlameSimple!!
        }
        _FireFlameSimple = ImageVector.Builder(
            name = "FireFlameSimple",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372.5f, 256.5f)
                lineToRelative(-0.7f, -1.9f)
                curveTo(337.8f, 160.8f, 282f, 76.5f, 209.1f, 8.5f)
                lineToRelative(-3.3f, -3f)
                curveTo(202.1f, 2f, 197.1f, 0f, 192f, 0f)
                reflectiveCurveToRelative(-10.1f, 2f, -13.8f, 5.5f)
                lineToRelative(-3.3f, 3f)
                curveTo(102f, 76.5f, 46.2f, 160.8f, 12.2f, 254.6f)
                lineToRelative(-0.7f, 1.9f)
                curveTo(3.9f, 277.3f, 0f, 299.4f, 0f, 321.6f)
                curveTo(0f, 426.7f, 86.8f, 512f, 192f, 512f)
                reflectiveCurveToRelative(192f, -85.3f, 192f, -190.4f)
                curveToRelative(0f, -22.2f, -3.9f, -44.2f, -11.5f, -65.1f)
                close()
                moveToRelative(-90.8f, 49.5f)
                curveToRelative(4.1f, 9.3f, 6.2f, 19.4f, 6.2f, 29.5f)
                curveToRelative(0f, 53f, -43f, 96.5f, -96f, 96.5f)
                reflectiveCurveToRelative(-96f, -43.5f, -96f, -96.5f)
                curveToRelative(0f, -10.1f, 2.1f, -20.3f, 6.2f, -29.5f)
                lineToRelative(1.9f, -4.3f)
                curveToRelative(15.8f, -35.4f, 37.9f, -67.7f, 65.3f, -95.1f)
                lineToRelative(8.9f, -8.9f)
                curveToRelative(3.6f, -3.6f, 8.5f, -5.6f, 13.6f, -5.6f)
                reflectiveCurveToRelative(10f, 2f, 13.6f, 5.6f)
                lineToRelative(8.9f, 8.9f)
                curveToRelative(27.4f, 27.4f, 49.6f, 59.7f, 65.3f, 95.1f)
                lineToRelative(1.9f, 4.3f)
                close()
            }
        }.build()
        return _FireFlameSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FireFlameSimple: ImageVector? = null
