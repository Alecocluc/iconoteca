package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VolleyballBall: ImageVector
    get() {
        if (_VolleyballBall != null) {
            return _VolleyballBall!!
        }
        _VolleyballBall = ImageVector.Builder(
            name = "VolleyballBall",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 258.9f)
                curveToRelative(-23.4f, 8f, -47.8f, 13.1f, -72.6f, 15.1f)
                curveToRelative(5.9f, -98.6f, -30.7f, -191.1f, -94.9f, -258.3f)
                curveToRelative(97.8f, 36f, 167.5f, 130f, 167.5f, 240.3f)
                curveToRelative(0f, 1f, 0f, 1.9f, 0f, 2.9f)
                close()
                moveToRelative(-5.9f, 52f)
                curveToRelative(-5.2f, 23.7f, -13.6f, 46.2f, -24.9f, 66.9f)
                curveToRelative(-94.7f, 52.2f, -214f, 50f, -308.4f, -13.6f)
                curveToRelative(21.7f, -31.3f, 49.8f, -58.9f, 83.8f, -80.5f)
                curveToRelative(79.5f, 41.6f, 168.5f, 49.1f, 249.5f, 27.1f)
                close()
                moveTo(279.7f, 241.6f)
                curveToRelative(-3.7f, -89.7f, -41.7f, -170.5f, -101.3f, -229.7f)
                curveToRelative(22.3f, -7.1f, 46f, -11.2f, 70.5f, -11.9f)
                curveToRelative(92.5f, 55.9f, 150.3f, 160.3f, 142.4f, 273.8f)
                curveToRelative(-38f, -3.2f, -75.9f, -13.7f, -111.6f, -32.3f)
                close()
                moveTo(130.5f, 32.8f)
                curveTo(149.1f, 49.1f, 165.8f, 67.7f, 179.9f, 88.2f)
                curveTo(91.5f, 132.3f, 29.7f, 210.3f, 3.7f, 299.5f)
                curveTo(1.3f, 285.3f, 0f, 270.8f, 0f, 256f)
                curveTo(0f, 160.2f, 52.6f, 76.7f, 130.5f, 32.8f)
                close()
                moveToRelative(73.4f, 97f)
                curveToRelative(16.3f, 34.5f, 26.1f, 72.6f, 27.9f, 112.8f)
                curveToRelative(-75.8f, 48f, -126.8f, 121.3f, -148.3f, 202.5f)
                curveToRelative(-17.6f, -16.1f, -33f, -34.6f, -45.5f, -55f)
                curveToRelative(2.1f, -108.1f, 63.7f, -210.4f, 165.9f, -260.3f)
                close()
                moveTo(256f, 512f)
                curveToRelative(-47.7f, 0f, -92.3f, -13f, -130.5f, -35.7f)
                curveToRelative(4.8f, -24.3f, 12.6f, -48f, 23.2f, -70.4f)
                curveToRelative(82.4f, 54.4f, 180.8f, 68.9f, 271f, 47f)
                curveToRelative(-44.4f, 37f, -101.5f, 59.2f, -163.7f, 59.2f)
                close()
            }
        }.build()
        return _VolleyballBall!!
    }

@Suppress("ObjectPropertyName")
private var _VolleyballBall: ImageVector? = null
