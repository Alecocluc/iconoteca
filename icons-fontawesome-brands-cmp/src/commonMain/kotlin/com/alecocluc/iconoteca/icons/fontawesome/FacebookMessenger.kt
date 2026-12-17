package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.FacebookMessenger: ImageVector
    get() {
        if (_FacebookMessenger != null) {
            return _FacebookMessenger!!
        }
        _FacebookMessenger = ImageVector.Builder(
            name = "FacebookMessenger",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256.6f, 8f)
                curveToRelative(-140f, 0f, -248.6f, 102.3f, -248.6f, 240.6f)
                curveToRelative(0f, 72.3f, 29.7f, 134.8f, 78.1f, 177.9f)
                curveToRelative(8.3f, 7.5f, 6.6f, 11.9f, 8f, 58.2f)
                curveToRelative(0.1f, 3.2f, 1f, 6.4f, 2.6f, 9.2f)
                reflectiveCurveToRelative(3.9f, 5.2f, 6.7f, 6.9f)
                reflectiveCurveToRelative(5.9f, 2.8f, 9.1f, 3f)
                reflectiveCurveToRelative(6.5f, -0.3f, 9.5f, -1.6f)
                curveTo(174.9f, 479f, 175.6f, 477.2f, 184.6f, 479.6f)
                curveTo(337.8f, 521.8f, 504f, 423.7f, 504f, 248.6f)
                curveTo(504f, 110.3f, 396.6f, 8f, 256.6f, 8f)
                close()
                moveTo(405.8f, 193.1f)
                lineToRelative(-73f, 115.6f)
                curveToRelative(-2.8f, 4.3f, -6.4f, 8.1f, -10.6f, 11f)
                reflectiveCurveToRelative(-9.1f, 4.8f, -14.1f, 5.8f)
                reflectiveCurveToRelative(-10.3f, 0.8f, -15.3f, -0.4f)
                reflectiveCurveToRelative(-9.7f, -3.4f, -13.8f, -6.4f)
                lineToRelative(-58.1f, -43.5f)
                curveToRelative(-2.6f, -1.9f, -5.8f, -3f, -9f, -3f)
                reflectiveCurveToRelative(-6.4f, 1.1f, -9f, 3f)
                lineToRelative(-78.4f, 59.4f)
                curveToRelative(-10.5f, 7.9f, -24.2f, -4.6f, -17.1f, -15.7f)
                lineToRelative(73f, -115.6f)
                curveToRelative(2.8f, -4.3f, 6.4f, -8.1f, 10.6f, -11f)
                reflectiveCurveToRelative(9.1f, -4.8f, 14.1f, -5.8f)
                reflectiveCurveToRelative(10.3f, -0.8f, 15.3f, 0.4f)
                reflectiveCurveToRelative(9.7f, 3.4f, 13.9f, 6.4f)
                lineToRelative(58.1f, 43.5f)
                curveToRelative(2.6f, 1.9f, 5.8f, 3f, 9f, 3f)
                reflectiveCurveToRelative(6.4f, -1.1f, 9f, -3f)
                lineToRelative(78.4f, -59.4f)
                curveToRelative(10.4f, -8f, 24.1f, 4.5f, 17.1f, 15.6f)
                close()
            }
        }.build()
        return _FacebookMessenger!!
    }

@Suppress("ObjectPropertyName")
private var _FacebookMessenger: ImageVector? = null
