package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Odnoklassniki: ImageVector
    get() {
        if (_Odnoklassniki != null) {
            return _Odnoklassniki!!
        }
        _Odnoklassniki = ImageVector.Builder(
            name = "Odnoklassniki",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275.1f, 334f)
                curveToRelative(-27.4f, 17.4f, -65.1f, 24.3f, -90f, 26.9f)
                lineToRelative(20.9f, 20.6f)
                lineToRelative(76.3f, 76.3f)
                curveToRelative(27.9f, 28.6f, -17.5f, 73.3f, -45.7f, 45.7f)
                curveToRelative(-19.1f, -19.4f, -47.1f, -47.4f, -76.3f, -76.6f)
                lineTo(84f, 503.4f)
                curveToRelative(-28.2f, 27.5f, -73.6f, -17.6f, -45.4f, -45.7f)
                curveToRelative(19.4f, -19.4f, 47.1f, -47.4f, 76.3f, -76.3f)
                lineToRelative(20.6f, -20.6f)
                curveToRelative(-24.6f, -2.6f, -62.9f, -9.1f, -90.6f, -26.9f)
                curveToRelative(-32.6f, -21f, -46.9f, -33.3f, -34.3f, -59f)
                curveToRelative(7.4f, -14.6f, 27.7f, -26.9f, 54.6f, -5.7f)
                curveToRelative(0f, 0f, 36.3f, 28.9f, 94.9f, 28.9f)
                reflectiveCurveTo(255f, 269.2f, 255f, 269.2f)
                curveToRelative(26.9f, -21.1f, 47.1f, -8.9f, 54.6f, 5.7f)
                curveToRelative(12.4f, 25.7f, -1.9f, 38f, -34.5f, 59.1f)
                close()
                moveToRelative(14.6f, -204.7f)
                arcToRelative(129.7f, 129.7f, 0f, true, true, -259.4f, 0.4f)
                arcToRelative(129.7f, 129.7f, 0f, true, true, 259.4f, -0.4f)
                close()
                moveToRelative(-193.4f, 0.4f)
                arcToRelative(63.7f, 63.7f, 0f, true, false, 127.4f, -0.4f)
                arcToRelative(63.7f, 63.7f, 0f, true, false, -127.4f, 0.4f)
                close()
            }
        }.build()
        return _Odnoklassniki!!
    }

@Suppress("ObjectPropertyName")
private var _Odnoklassniki: ImageVector? = null
