package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Uber: ImageVector
    get() {
        if (_Uber != null) {
            return _Uber!!
        }
        _Uber = ImageVector.Builder(
            name = "Uber",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(414.1f, 32f)
                lineTo(33.9f, 32f)
                curveTo(15.2f, 32f, 0f, 47.2f, 0f, 65.9f)
                lineTo(0f, 446f)
                curveToRelative(0f, 18.8f, 15.2f, 34f, 33.9f, 34f)
                lineTo(414f, 480f)
                curveToRelative(18.7f, 0f, 33.9f, -15.2f, 33.9f, -33.9f)
                lineToRelative(0f, -380.2f)
                curveTo(448f, 47.2f, 432.8f, 32f, 414.1f, 32f)
                close()
                moveTo(237.6f, 391.1f)
                curveTo(163f, 398.6f, 96.4f, 344.2f, 88.9f, 269.6f)
                lineToRelative(94.4f, 0f)
                lineToRelative(0f, 20.4f)
                curveToRelative(0f, 3.7f, 3f, 6.8f, 6.8f, 6.8f)
                lineToRelative(67.9f, 0f)
                curveToRelative(3.7f, 0f, 6.8f, -3f, 6.8f, -6.8f)
                lineToRelative(0f, -67.9f)
                curveToRelative(0f, -3.7f, -3f, -6.8f, -6.8f, -6.8f)
                lineToRelative(-67.9f, 0f)
                curveToRelative(-3.7f, 0f, -6.8f, 3f, -6.8f, 6.8f)
                lineToRelative(0f, 20.4f)
                lineToRelative(-94.4f, 0f)
                curveToRelative(7f, -69.4f, 65.4f, -122.2f, 135.1f, -122.2f)
                reflectiveCurveToRelative(128.1f, 52.8f, 135.1f, 122.2f)
                curveToRelative(7.5f, 74.5f, -46.9f, 141.1f, -121.5f, 148.6f)
                close()
            }
        }.build()
        return _Uber!!
    }

@Suppress("ObjectPropertyName")
private var _Uber: ImageVector? = null
