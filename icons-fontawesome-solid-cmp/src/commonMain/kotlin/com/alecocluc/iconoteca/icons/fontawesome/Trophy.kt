package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Trophy: ImageVector
    get() {
        if (_Trophy != null) {
            return _Trophy!!
        }
        _Trophy = ImageVector.Builder(
            name = "Trophy",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144.3f, 0f)
                lineToRelative(224f, 0f)
                curveToRelative(26.5f, 0f, 48.1f, 21.8f, 47.1f, 48.2f)
                curveToRelative(-0.2f, 5.3f, -0.4f, 10.6f, -0.7f, 15.8f)
                lineToRelative(49.6f, 0f)
                curveToRelative(26.1f, 0f, 49.1f, 21.6f, 47.1f, 49.8f)
                curveToRelative(-7.5f, 103.7f, -60.5f, 160.7f, -118f, 190.5f)
                curveToRelative(-15.8f, 8.2f, -31.9f, 14.3f, -47.2f, 18.8f)
                curveToRelative(-20.2f, 28.6f, -41.2f, 43.7f, -57.9f, 51.8f)
                lineToRelative(0f, 73.1f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -73.1f)
                curveToRelative(-16f, -7.7f, -35.9f, -22f, -55.3f, -48.3f)
                curveToRelative(-18.4f, -4.8f, -38.4f, -12.1f, -57.9f, -23.1f)
                curveToRelative(-54.1f, -30.3f, -102.9f, -87.4f, -109.9f, -189.9f)
                curveToRelative(-1.9f, -28.1f, 21f, -49.7f, 47.1f, -49.7f)
                lineToRelative(49.6f, 0f)
                curveToRelative(-0.3f, -5.2f, -0.5f, -10.4f, -0.7f, -15.8f)
                curveToRelative(-1f, -26.5f, 20.6f, -48.2f, 47.1f, -48.2f)
                close()
                moveTo(101.5f, 112f)
                lineToRelative(-52.4f, 0f)
                curveToRelative(6.2f, 84.7f, 45.1f, 127.1f, 85.2f, 149.6f)
                curveToRelative(-14.4f, -37.3f, -26.3f, -86f, -32.8f, -149.6f)
                close()
                moveTo(380f, 256.8f)
                curveToRelative(40.5f, -23.8f, 77.1f, -66.1f, 83.3f, -144.8f)
                lineTo(411f, 112f)
                curveToRelative(-6.2f, 60.9f, -17.4f, 108.2f, -31f, 144.8f)
                close()
            }
        }.build()
        return _Trophy!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy: ImageVector? = null
