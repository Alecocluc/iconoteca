package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ring: ImageVector
    get() {
        if (_Ring != null) {
            return _Ring!!
        }
        _Ring = ImageVector.Builder(
            name = "Ring",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 208f)
                curveToRelative(0f, 7.8f, 4.4f, 18.7f, 17.1f, 30.3f)
                curveToRelative(45.4f, -24.2f, 107.7f, -38.3f, 174.9f, -38.3f)
                reflectiveCurveToRelative(129.5f, 14.1f, 174.9f, 38.3f)
                curveToRelative(12.8f, -11.6f, 17.1f, -22.5f, 17.1f, -30.3f)
                curveToRelative(0f, -12.3f, -10.8f, -32f, -47.9f, -50.6f)
                curveToRelative(-35.2f, -17.6f, -86.1f, -29.4f, -144.1f, -29.4f)
                reflectiveCurveToRelative(-108.9f, 11.8f, -144.1f, 29.4f)
                curveTo(74.8f, 176f, 64f, 195.7f, 64f, 208f)
                close()
                moveToRelative(192f, 40f)
                curveToRelative(-47f, 0f, -89.3f, 7.6f, -122.9f, 19.7f)
                curveToRelative(33.2f, 12.4f, 75.7f, 20.3f, 122.9f, 20.3f)
                reflectiveCurveToRelative(89.7f, -7.8f, 122.9f, -20.3f)
                curveTo(345.3f, 255.6f, 303f, 248f, 256f, 248f)
                close()
                moveTo(0f, 208f)
                curveTo(0f, 158.4f, 39.4f, 122.2f, 83.3f, 100.2f)
                curveTo(129.1f, 77.3f, 190.3f, 64f, 256f, 64f)
                reflectiveCurveToRelative(126.9f, 13.3f, 172.7f, 36.2f)
                curveToRelative(43.9f, 22f, 83.3f, 58.2f, 83.3f, 107.8f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 49.6f, -39.4f, 85.8f, -83.3f, 107.8f)
                curveToRelative(-45.9f, 22.9f, -107f, 36.2f, -172.7f, 36.2f)
                reflectiveCurveTo(129.1f, 434.7f, 83.3f, 411.8f)
                curveTo(39.4f, 389.8f, 0f, 353.6f, 0f, 304f)
                lineToRelative(0f, -96f)
                close()
            }
        }.build()
        return _Ring!!
    }

@Suppress("ObjectPropertyName")
private var _Ring: ImageVector? = null
