package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Foursquare: ImageVector
    get() {
        if (_Foursquare != null) {
            return _Foursquare!!
        }
        _Foursquare = ImageVector.Builder(
            name = "Foursquare",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(331.1f, 3f)
                lineTo(57.9f, 3f)
                curveTo(20.4f, 3f, 8f, 31.3f, 8f, 49.1f)
                lineTo(8f, 482.9f)
                curveToRelative(0f, 20.3f, 12.1f, 27.7f, 18.2f, 30.1f)
                curveToRelative(6.2f, 2.5f, 22.8f, 4.6f, 32.9f, -7.1f)
                curveToRelative(128.9f, -149.4f, 131.1f, -151.9f, 131.1f, -151.9f)
                curveToRelative(3.1f, -3.4f, 3.4f, -3.1f, 6.8f, -3.1f)
                lineToRelative(83.4f, 0f)
                curveToRelative(35.1f, 0f, 40.6f, -25.2f, 44.3f, -39.7f)
                lineToRelative(48.6f, -243f)
                curveTo(381.8f, 25.8f, 371.1f, 3f, 331.1f, 3f)
                close()
                moveTo(314.8f, 76.8f)
                lineToRelative(-11.4f, 59.7f)
                curveToRelative(-1.2f, 6.5f, -9.5f, 13.2f, -16.9f, 13.2f)
                lineToRelative(-106.4f, 0f)
                curveToRelative(-12f, 0f, -20.6f, 8.3f, -20.6f, 20.3f)
                lineToRelative(0f, 13f)
                curveToRelative(0f, 12f, 8.6f, 20.6f, 20.6f, 20.6f)
                lineToRelative(90.4f, 0f)
                curveToRelative(8.3f, 0f, 16.6f, 9.2f, 14.8f, 18.2f)
                curveToRelative(-1.8f, 8.9f, -10.5f, 53.8f, -11.4f, 58.8f)
                curveToRelative(-0.9f, 4.9f, -6.8f, 13.5f, -16.9f, 13.5f)
                lineToRelative(-73.5f, 0f)
                curveToRelative(-13.5f, 0f, -17.2f, 1.8f, -26.5f, 12.6f)
                curveToRelative(0f, 0f, -8.9f, 11.4f, -89.5f, 108.3f)
                curveToRelative(-0.9f, 0.9f, -1.8f, 0.6f, -1.8f, -0.3f)
                lineToRelative(0f, -338.8f)
                curveToRelative(0f, -7.7f, 6.8f, -16.6f, 16.6f, -16.6f)
                lineToRelative(219f, 0f)
                curveToRelative(8.2f, 0f, 15.6f, 7.7f, 13.5f, 17.5f)
                close()
            }
        }.build()
        return _Foursquare!!
    }

@Suppress("ObjectPropertyName")
private var _Foursquare: ImageVector? = null
