package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Zoom: ImageVector
    get() {
        if (_Zoom != null) {
            return _Zoom!!
        }
        _Zoom = ImageVector.Builder(
            name = "Zoom",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134.2f, 326.6f)
                lineToRelative(-114.4f, 0f)
                curveToRelative(-8f, 0f, -15.2f, -4.8f, -18.3f, -12.2f)
                reflectiveCurveTo(0.1f, 298.6f, 5.8f, 292.9f)
                lineToRelative(79.3f, -79.3f)
                lineToRelative(-56.8f, 0f)
                curveTo(12.7f, 213.6f, 0f, 201f, 0f, 185.4f)
                lineToRelative(105.5f, 0f)
                curveToRelative(8f, 0f, 15.2f, 4.8f, 18.3f, 12.2f)
                reflectiveCurveToRelative(1.4f, 15.9f, -4.3f, 21.6f)
                lineToRelative(-79.3f, 79.3f)
                lineToRelative(65.7f, 0f)
                curveToRelative(15.6f, 0f, 28.3f, 12.6f, 28.3f, 28.3f)
                close()
                moveTo(640f, 238.3f)
                curveToRelative(0f, -30.4f, -24.7f, -55.1f, -55.1f, -55.1f)
                curveToRelative(-16.2f, 0f, -30.9f, 7.1f, -41f, 18.3f)
                curveToRelative(-10.1f, -11.2f, -24.7f, -18.3f, -41f, -18.3f)
                curveToRelative(-30.4f, 0f, -55.1f, 24.7f, -55.1f, 55.1f)
                lineToRelative(0f, 88.3f)
                curveToRelative(15.6f, 0f, 28.3f, -12.7f, 28.3f, -28.3f)
                lineToRelative(0f, -60f)
                curveToRelative(0f, -14.8f, 12f, -26.8f, 26.8f, -26.8f)
                reflectiveCurveToRelative(26.8f, 12f, 26.8f, 26.8f)
                lineToRelative(0f, 60f)
                curveToRelative(0f, 15.6f, 12.6f, 28.3f, 28.3f, 28.3f)
                lineToRelative(0f, -88.3f)
                curveToRelative(0f, -14.8f, 12f, -26.8f, 26.8f, -26.8f)
                reflectiveCurveToRelative(26.8f, 12f, 26.8f, 26.8f)
                lineToRelative(0f, 60f)
                curveToRelative(0f, 15.6f, 12.6f, 28.3f, 28.3f, 28.3f)
                lineToRelative(0f, -88.3f)
                close()
                moveTo(288.2f, 256f)
                arcToRelative(72.8f, 72.8f, 0f, true, true, 145.5f, 0f)
                arcToRelative(72.8f, 72.8f, 0f, true, true, -145.5f, 0f)
                close()
                moveToRelative(117.3f, 0f)
                arcToRelative(44.5f, 44.5f, 0f, true, false, -89f, 0f)
                arcToRelative(44.5f, 44.5f, 0f, true, false, 89f, 0f)
                close()
                moveToRelative(-274.1f, 0f)
                arcToRelative(72.8f, 72.8f, 0f, true, true, 145.5f, 0f)
                arcToRelative(72.8f, 72.8f, 0f, true, true, -145.5f, 0f)
                close()
                moveToRelative(117.3f, 0f)
                arcToRelative(44.5f, 44.5f, 0f, true, false, -89f, 0f)
                arcToRelative(44.5f, 44.5f, 0f, true, false, 89f, 0f)
                close()
            }
        }.build()
        return _Zoom!!
    }

@Suppress("ObjectPropertyName")
private var _Zoom: ImageVector? = null
