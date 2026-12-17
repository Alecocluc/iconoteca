package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Panorama: ImageVector
    get() {
        if (_Panorama != null) {
            return _Panorama!!
        }
        _Panorama = ImageVector.Builder(
            name = "Panorama",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.9f, 48f)
                curveTo(19.7f, 48f, 0f, 67.7f, 0f, 91.9f)
                lineTo(0f, 420.1f)
                curveToRelative(0f, 24.3f, 19.7f, 43.9f, 43.9f, 43.9f)
                curveToRelative(5.5f, 0f, 10.7f, -1f, 15.7f, -2.9f)
                curveToRelative(12.9f, -4.9f, 103.4f, -37.1f, 228.4f, -37.1f)
                reflectiveCurveToRelative(215.5f, 32.3f, 228.4f, 37.1f)
                curveToRelative(5f, 1.9f, 10.2f, 2.9f, 15.7f, 2.9f)
                curveToRelative(24.3f, 0f, 43.9f, -19.7f, 43.9f, -43.9f)
                lineToRelative(0f, -328.2f)
                curveToRelative(0f, -24.3f, -19.7f, -43.9f, -43.9f, -43.9f)
                curveToRelative(-5.5f, 0f, -10.7f, 1f, -15.7f, 2.9f)
                curveToRelative(-12.9f, 4.9f, -103.4f, 37.1f, -228.4f, 37.1f)
                reflectiveCurveTo(72.5f, 55.7f, 59.6f, 50.9f)
                curveTo(54.6f, 49f, 49.4f, 48f, 43.9f, 48f)
                close()
                moveTo(72f, 176f)
                arcToRelative(40f, 40f, 0f, true, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, -80f, 0f)
                close()
                moveToRelative(264.1f, -16f)
                curveToRelative(7.5f, 0f, 14.6f, 3.6f, 19.1f, 9.6f)
                lineTo(479.7f, 336.2f)
                curveToRelative(5.9f, 7.9f, 6.4f, 18.5f, 1.3f, 26.9f)
                reflectiveCurveToRelative(-14.8f, 12.8f, -24.5f, 11.1f)
                curveToRelative(-45.8f, -7.8f, -103.3f, -14.2f, -168.4f, -14.2f)
                curveToRelative(-65.6f, 0f, -123.4f, 6.5f, -169.3f, 14.4f)
                curveToRelative(-9.8f, 1.7f, -19.7f, -2.9f, -24.7f, -11.5f)
                reflectiveCurveToRelative(-4.3f, -19.4f, 1.9f, -27.2f)
                lineTo(165.3f, 249f)
                curveToRelative(4.6f, -5.7f, 11.5f, -9f, 18.7f, -9f)
                reflectiveCurveToRelative(14.2f, 3.3f, 18.7f, 9f)
                lineToRelative(27.5f, 34.4f)
                lineToRelative(86.7f, -113.9f)
                curveToRelative(4.6f, -6f, 11.7f, -9.5f, 19.2f, -9.5f)
                close()
            }
        }.build()
        return _Panorama!!
    }

@Suppress("ObjectPropertyName")
private var _Panorama: ImageVector? = null
