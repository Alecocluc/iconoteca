package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Upwork: ImageVector
    get() {
        if (_Upwork != null) {
            return _Upwork!!
        }
        _Upwork = ImageVector.Builder(
            name = "Upwork",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(493.9f, 295.6f)
                curveToRelative(-50.3f, 0f, -83.5f, -38.9f, -92.8f, -53.9f)
                curveToRelative(11.9f, -95.3f, 46.8f, -125.4f, 92.8f, -125.4f)
                curveToRelative(45.5f, 0f, 80.9f, 36.4f, 80.9f, 89.7f)
                reflectiveCurveToRelative(-35.4f, 89.7f, -80.9f, 89.7f)
                lineToRelative(0f, -0.1f)
                close()
                moveToRelative(0f, -237.8f)
                curveToRelative(-81.9f, 0f, -127.8f, 53.4f, -141f, 108.4f)
                curveToRelative(-14.9f, -28f, -25.9f, -65.5f, -34.5f, -100.3f)
                lineToRelative(-113.2f, 0f)
                lineToRelative(0f, 141f)
                curveToRelative(0f, 51.1f, -23.3f, 89f, -68.8f, 89f)
                reflectiveCurveToRelative(-71.6f, -37.8f, -71.6f, -89f)
                lineToRelative(0.5f, -141f)
                lineToRelative(-65.3f, 0f)
                lineToRelative(0f, 141f)
                curveToRelative(0f, 41.1f, 13.3f, 78.4f, 37.6f, 105.1f)
                curveToRelative(25f, 27.5f, 59.2f, 41.8f, 98.8f, 41.8f)
                curveToRelative(78.8f, 0f, 133.8f, -60.4f, 133.8f, -146.9f)
                lineToRelative(0f, -94.8f)
                curveToRelative(8.2f, 31.2f, 27.8f, 91.1f, 65.3f, 143.6f)
                lineToRelative(-35f, 199.4f)
                lineToRelative(66.4f, 0f)
                lineToRelative(23.1f, -141.3f)
                curveToRelative(7.6f, 6.3f, 15.7f, 12f, 24.2f, 17f)
                curveToRelative(22.2f, 14f, 47.7f, 21.9f, 73.9f, 22.8f)
                curveToRelative(0f, 0f, 4f, 0.2f, 6.1f, 0.2f)
                curveToRelative(81.2f, 0f, 145.9f, -62.9f, 145.9f, -147.8f)
                reflectiveCurveTo(575.3f, 57.9f, 494.1f, 57.9f)
                lineToRelative(-0.2f, -0.1f)
                close()
            }
        }.build()
        return _Upwork!!
    }

@Suppress("ObjectPropertyName")
private var _Upwork: ImageVector? = null
