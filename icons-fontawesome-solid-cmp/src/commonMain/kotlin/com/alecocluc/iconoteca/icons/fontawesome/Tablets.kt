package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tablets: ImageVector
    get() {
        if (_Tablets != null) {
            return _Tablets!!
        }
        _Tablets = ImageVector.Builder(
            name = "Tablets",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(495.3f, 76.6f)
                curveToRelative(-4.6f, -8.7f, -16.3f, -9.7f, -23.3f, -2.7f)
                lineTo(297.9f, 248f)
                curveToRelative(-7f, 7f, -6f, 18.7f, 2.7f, 23.3f)
                curveToRelative(20.1f, 10.7f, 43f, 16.7f, 67.4f, 16.7f)
                curveToRelative(79.5f, 0f, 144f, -64.5f, 144f, -144f)
                curveToRelative(0f, -24.3f, -6f, -47.3f, -16.7f, -67.4f)
                close()
                moveTo(240.7f, 211.4f)
                curveToRelative(4.6f, 8.7f, 16.3f, 9.7f, 23.3f, 2.7f)
                lineTo(438.1f, 40f)
                curveToRelative(7f, -7f, 6f, -18.7f, -2.7f, -23.3f)
                curveToRelative(-20.1f, -10.7f, -43f, -16.7f, -67.4f, -16.7f)
                curveToRelative(-79.5f, 0f, -144f, 64.5f, -144f, 144f)
                curveToRelative(0f, 24.3f, 6f, 47.3f, 16.7f, 67.4f)
                close()
                moveTo(144f, 224f)
                curveTo(79.2f, 224f, 24.4f, 266.8f, 6.3f, 325.6f)
                curveTo(3.4f, 335.1f, 11f, 344f, 20.9f, 344f)
                lineToRelative(246.2f, 0f)
                curveToRelative(9.9f, 0f, 17.5f, -8.9f, 14.6f, -18.4f)
                curveToRelative(-0.9f, -3f, -1.9f, -5.9f, -3f, -8.7f)
                curveToRelative(-37.4f, -18.1f, -68f, -48f, -87f, -84.8f)
                curveToRelative(-14.9f, -5.2f, -30.9f, -8.1f, -47.6f, -8.1f)
                close()
                moveTo(281.7f, 410.4f)
                curveToRelative(2.9f, -9.5f, -4.7f, -18.4f, -14.6f, -18.4f)
                lineTo(20.9f, 392f)
                curveTo(11f, 392f, 3.4f, 400.9f, 6.3f, 410.4f)
                curveTo(24.4f, 469.2f, 79.2f, 512f, 144f, 512f)
                reflectiveCurveToRelative(119.6f, -42.8f, 137.7f, -101.6f)
                close()
            }
        }.build()
        return _Tablets!!
    }

@Suppress("ObjectPropertyName")
private var _Tablets: ImageVector? = null
