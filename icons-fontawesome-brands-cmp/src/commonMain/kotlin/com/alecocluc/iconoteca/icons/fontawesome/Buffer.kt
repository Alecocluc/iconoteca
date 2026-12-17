package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Buffer: ImageVector
    get() {
        if (_Buffer != null) {
            return _Buffer!!
        }
        _Buffer = ImageVector.Builder(
            name = "Buffer",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428.2f, 380.7f)
                lineTo(231.7f, 478.5f)
                curveToRelative(-2.3f, 1f, -4.8f, 1.5f, -7.3f, 1.5f)
                reflectiveCurveToRelative(-5f, -0.5f, -7.3f, -1.5f)
                lineTo(20.5f, 380.7f)
                curveToRelative(-4f, -2f, -4f, -5.3f, 0f, -7.3f)
                lineTo(67.6f, 350f)
                curveToRelative(2.3f, -1f, 4.8f, -1.5f, 7.3f, -1.5f)
                reflectiveCurveToRelative(5f, 0.5f, 7.3f, 1.5f)
                lineToRelative(134.8f, 67f)
                curveToRelative(2.3f, 1f, 4.8f, 1.5f, 7.3f, 1.5f)
                reflectiveCurveToRelative(5f, -0.5f, 7.3f, -1.5f)
                lineToRelative(134.8f, -67f)
                curveToRelative(2.3f, -1f, 4.8f, -1.5f, 7.3f, -1.5f)
                reflectiveCurveToRelative(5f, 0.5f, 7.3f, 1.5f)
                lineToRelative(47.1f, 23.4f)
                curveToRelative(4f, 2f, 4f, 5.2f, 0f, 7.2f)
                close()
                moveToRelative(0f, -136.5f)
                lineToRelative(-47.1f, -23.4f)
                curveToRelative(-2.3f, -1f, -4.8f, -1.5f, -7.3f, -1.5f)
                reflectiveCurveToRelative(-5f, 0.5f, -7.3f, 1.5f)
                lineTo(231.7f, 287.8f)
                curveToRelative(-2.3f, 1f, -4.8f, 1.5f, -7.3f, 1.5f)
                reflectiveCurveToRelative(-5f, -0.5f, -7.3f, -1.5f)
                lineTo(82.3f, 220.7f)
                curveToRelative(-2.3f, -1f, -4.8f, -1.5f, -7.3f, -1.5f)
                reflectiveCurveToRelative(-5f, 0.5f, -7.3f, 1.5f)
                lineTo(20.5f, 244.1f)
                curveToRelative(-4f, 2f, -4f, 5.3f, 0f, 7.3f)
                lineToRelative(196.5f, 97.8f)
                curveToRelative(2.3f, 1f, 4.8f, 1.5f, 7.3f, 1.5f)
                reflectiveCurveToRelative(5f, -0.5f, 7.3f, -1.5f)
                lineToRelative(196.5f, -97.8f)
                curveToRelative(4f, -2f, 4f, -5.3f, 0f, -7.3f)
                close()
                moveTo(20.5f, 130.4f)
                lineTo(217f, 220.7f)
                curveToRelative(4.7f, 1.9f, 10f, 1.9f, 14.7f, 0f)
                lineToRelative(196.5f, -90.3f)
                curveToRelative(4f, -1.9f, 4f, -4.9f, 0f, -6.7f)
                lineTo(231.7f, 33.4f)
                curveToRelative(-4.7f, -1.9f, -10f, -1.9f, -14.7f, 0f)
                lineTo(20.5f, 123.7f)
                curveToRelative(-4f, 1.8f, -4f, 4.9f, 0f, 6.7f)
                close()
            }
        }.build()
        return _Buffer!!
    }

@Suppress("ObjectPropertyName")
private var _Buffer: ImageVector? = null
