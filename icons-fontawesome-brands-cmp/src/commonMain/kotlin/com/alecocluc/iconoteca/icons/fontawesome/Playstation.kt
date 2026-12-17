package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Playstation: ImageVector
    get() {
        if (_Playstation != null) {
            return _Playstation!!
        }
        _Playstation = ImageVector.Builder(
            name = "Playstation",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(571f, 372.3f)
                curveToRelative(-11.3f, 14.2f, -38.8f, 24.3f, -38.8f, 24.3f)
                lineToRelative(-205.1f, 73.6f)
                lineToRelative(0f, -54.3f)
                lineToRelative(150.9f, -53.8f)
                curveToRelative(17.1f, -6.1f, 19.8f, -14.8f, 5.8f, -19.4f)
                curveToRelative(-13.9f, -4.6f, -39.1f, -3.3f, -56.2f, 2.9f)
                lineToRelative(-100.5f, 35.5f)
                lineToRelative(0f, -56.4f)
                curveToRelative(23.2f, -7.8f, 47.1f, -13.6f, 75.7f, -16.8f)
                curveToRelative(40.9f, -4.5f, 90.9f, 0.6f, 130.2f, 15.5f)
                curveToRelative(44.2f, 14f, 49.2f, 34.7f, 38f, 48.9f)
                close()
                moveTo(346.6f, 279.8f)
                lineToRelative(0f, -139f)
                curveToRelative(0f, -16.3f, -3f, -31.3f, -18.3f, -35.6f)
                curveToRelative(-11.7f, -3.8f, -19f, 7.1f, -19f, 23.4f)
                lineToRelative(0f, 347.9f)
                lineToRelative(-93.8f, -29.8f)
                lineToRelative(0f, -414.7f)
                curveToRelative(39.9f, 7.4f, 98f, 24.9f, 129.2f, 35.4f)
                curveToRelative(79.5f, 27.3f, 106.4f, 61.3f, 106.4f, 137.8f)
                curveToRelative(0f, 74.5f, -46f, 102.8f, -104.5f, 74.6f)
                close()
                moveTo(43.3f, 410.2f)
                curveToRelative(-45.4f, -12.8f, -53f, -39.5f, -32.3f, -54.8f)
                curveToRelative(19.1f, -14.2f, 51.7f, -24.9f, 51.7f, -24.9f)
                lineToRelative(134.5f, -47.8f)
                lineToRelative(0f, 54.5f)
                lineToRelative(-96.8f, 34.6f)
                curveToRelative(-17.1f, 6.1f, -19.7f, 14.8f, -5.8f, 19.4f)
                reflectiveCurveToRelative(39.1f, 3.3f, 56.2f, -2.9f)
                lineToRelative(46.4f, -16.9f)
                lineToRelative(0f, 48.8f)
                curveToRelative(-51.6f, 9.3f, -101.4f, 7.3f, -153.9f, -10f)
                close()
            }
        }.build()
        return _Playstation!!
    }

@Suppress("ObjectPropertyName")
private var _Playstation: ImageVector? = null
