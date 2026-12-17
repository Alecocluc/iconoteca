package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Eye: ImageVector
    get() {
        if (_Eye != null) {
            return _Eye!!
        }
        _Eye = ImageVector.Builder(
            name = "Eye",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 32f)
                curveToRelative(-80.8f, 0f, -145.5f, 36.8f, -192.6f, 80.6f)
                curveToRelative(-46.8f, 43.5f, -78.1f, 95.4f, -93f, 131.1f)
                curveToRelative(-3.3f, 7.9f, -3.3f, 16.7f, 0f, 24.6f)
                curveToRelative(14.9f, 35.7f, 46.2f, 87.7f, 93f, 131.1f)
                curveToRelative(47.1f, 43.7f, 111.8f, 80.6f, 192.6f, 80.6f)
                reflectiveCurveToRelative(145.5f, -36.8f, 192.6f, -80.6f)
                curveToRelative(46.8f, -43.5f, 78.1f, -95.4f, 93f, -131.1f)
                curveToRelative(3.3f, -7.9f, 3.3f, -16.7f, 0f, -24.6f)
                curveToRelative(-14.9f, -35.7f, -46.2f, -87.7f, -93f, -131.1f)
                curveToRelative(-47.1f, -43.7f, -111.8f, -80.6f, -192.6f, -80.6f)
                close()
                moveTo(144f, 256f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(144f, -64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                curveToRelative(-11.5f, 0f, -22.3f, -3f, -31.7f, -8.4f)
                curveToRelative(-1f, 10.9f, -0.1f, 22.1f, 2.9f, 33.2f)
                curveToRelative(13.7f, 51.2f, 66.4f, 81.6f, 117.6f, 67.9f)
                reflectiveCurveToRelative(81.6f, -66.4f, 67.9f, -117.6f)
                curveToRelative(-12.2f, -45.7f, -55.5f, -74.8f, -101.1f, -70.8f)
                curveToRelative(5.3f, 9.3f, 8.4f, 20.1f, 8.4f, 31.7f)
                close()
            }
        }.build()
        return _Eye!!
    }

@Suppress("ObjectPropertyName")
private var _Eye: ImageVector? = null
