package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ParachuteBox: ImageVector
    get() {
        if (_ParachuteBox != null) {
            return _ParachuteBox!!
        }
        _ParachuteBox = ImageVector.Builder(
            name = "ParachuteBox",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 224f)
                curveTo(128f, 152.2f, 144.3f, 88.4f, 169.5f, 43.4f)
                curveTo(195.1f, -2.4f, 226.6f, -24f, 256f, -24f)
                reflectiveCurveToRelative(60.9f, 21.6f, 86.5f, 67.4f)
                curveTo(367.7f, 88.4f, 384f, 152.2f, 384f, 224f)
                lineToRelative(-104f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(8f, 0f)
                curveToRelative(9.3f, 0f, 18.1f, 2f, 26f, 5.5f)
                lineToRelative(118.4f, -101.5f)
                lineToRelative(-0.5f, 0f)
                curveToRelative(0f, -78.4f, -17.7f, -150.6f, -47.6f, -204f)
                curveToRelative(-6.1f, -11f, -12.9f, -21.3f, -20.3f, -30.9f)
                curveToRelative(86.5f, 35.9f, 147.8f, 115.1f, 147.8f, 218.9f)
                curveToRelative(0f, 7f, -3.1f, 13.7f, -8.4f, 18.2f)
                lineTo(347.4f, 360.1f)
                curveToRelative(3f, 7.4f, 4.6f, 15.4f, 4.6f, 23.9f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-64f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.4f, 1.6f, -16.5f, 4.6f, -23.9f)
                lineTo(8.4f, 226.2f)
                curveTo(3.1f, 221.7f, 0f, 215f, 0f, 208f)
                curveTo(0f, 104.2f, 61.3f, 24.9f, 147.8f, -10.9f)
                curveTo(140.5f, -1.4f, 133.7f, 9f, 127.6f, 20f)
                curveTo(97.7f, 73.4f, 80f, 145.6f, 80f, 224f)
                lineToRelative(-0.5f, 0f)
                lineToRelative(118.4f, 101.5f)
                curveToRelative(8f, -3.5f, 16.8f, -5.5f, 26f, -5.5f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-104f, 0f)
                close()
            }
        }.build()
        return _ParachuteBox!!
    }

@Suppress("ObjectPropertyName")
private var _ParachuteBox: ImageVector? = null
