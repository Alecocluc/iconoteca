package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.WatchmanMonitoring: ImageVector
    get() {
        if (_WatchmanMonitoring != null) {
            return _WatchmanMonitoring!!
        }
        _WatchmanMonitoring = ImageVector.Builder(
            name = "WatchmanMonitoring",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 16f)
                arcToRelative(240f, 240f, 0f, true, false, 0f, 480f)
                arcToRelative(240f, 240f, 0f, true, false, 0f, -480f)
                close()
                moveTo(121.7f, 429.1f)
                curveToRelative(-51.6f, -40.2f, -84.9f, -102.8f, -84.9f, -173.1f)
                curveToRelative(0f, -21.7f, 3.2f, -43.3f, 9.6f, -64.1f)
                lineToRelative(102.9f, -17.9f)
                lineToRelative(-0.1f, 11f)
                lineToRelative(-13.9f, 2f)
                reflectiveCurveToRelative(-0.1f, 12.5f, -0.1f, 19.5f)
                curveToRelative(0f, 2f, 0.4f, 4f, 1.2f, 5.8f)
                reflectiveCurveToRelative(2.1f, 3.4f, 3.7f, 4.6f)
                lineToRelative(9.5f, 7.4f)
                lineToRelative(-27.7f, 204.9f)
                close()
                moveTo(227.4f, 145.9f)
                lineToRelative(8.5f, -7.6f)
                reflectiveCurveToRelative(6.9f, -5.4f, -0.1f, -9.3f)
                curveToRelative(-7.2f, -4f, -39.5f, -34.5f, -39.5f, -34.5f)
                curveToRelative(-5.3f, -5.5f, -8.3f, -7.3f, -15.5f, 0f)
                curveToRelative(0f, 0f, -32.3f, 30.5f, -39.5f, 34.5f)
                curveToRelative(-7.1f, 4f, -0.1f, 9.3f, -0.1f, 9.3f)
                lineToRelative(8.5f, 7.6f)
                lineToRelative(0f, 4.4f)
                lineToRelative(-73.5f, -19.2f)
                curveToRelative(39.6f, -56.9f, 105.5f, -94.3f, 180f, -94.3f)
                curveToRelative(31.3f, 0f, 62.2f, 6.7f, 90.6f, 19.6f)
                reflectiveCurveToRelative(53.8f, 31.8f, 74.3f, 55.4f)
                lineToRelative(-193.5f, 37.7f)
                lineToRelative(0f, -3.6f)
                close()
                moveToRelative(34.1f, 329.3f)
                lineToRelative(-33.9f, -250.9f)
                lineToRelative(9.5f, -7.4f)
                curveToRelative(1.6f, -1.2f, 2.8f, -2.8f, 3.7f, -4.6f)
                reflectiveCurveToRelative(1.3f, -3.8f, 1.2f, -5.8f)
                curveToRelative(0f, -7f, -0.1f, -19.5f, -0.1f, -19.5f)
                lineToRelative(-13.9f, -2f)
                lineToRelative(-0.1f, -10.5f)
                lineToRelative(241.7f, 31.4f)
                curveToRelative(3.9f, 16.4f, 5.8f, 33.3f, 5.8f, 50.1f)
                curveToRelative(0f, 119.1f, -95.4f, 216.2f, -213.8f, 219.1f)
                close()
            }
        }.build()
        return _WatchmanMonitoring!!
    }

@Suppress("ObjectPropertyName")
private var _WatchmanMonitoring: ImageVector? = null
