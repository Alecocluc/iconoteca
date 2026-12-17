package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EarthAfrica: ImageVector
    get() {
        if (_EarthAfrica != null) {
            return _EarthAfrica!!
        }
        _EarthAfrica = ImageVector.Builder(
            name = "EarthAfrica",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(447.6f, 175f)
                curveToRelative(-31.6f, -74.6f, -105.5f, -127f, -191.6f, -127f)
                curveToRelative(-22.1f, 0f, -43.4f, 3.5f, -63.4f, 9.8f)
                curveToRelative(-0.4f, 2f, -0.6f, 4.1f, -0.6f, 6.2f)
                lineToRelative(0f, 73.4f)
                curveToRelative(0f, 12.5f, 10.1f, 22.6f, 22.6f, 22.6f)
                curveToRelative(6f, 0f, 11.8f, -2.4f, 16f, -6.6f)
                lineToRelative(16f, -16f)
                curveToRelative(6f, -6f, 14.1f, -9.4f, 22.6f, -9.4f)
                lineToRelative(5.5f, 0f)
                curveToRelative(28.5f, 0f, 42.8f, 34.5f, 22.6f, 54.6f)
                curveToRelative(-6f, 6f, -14.1f, 9.4f, -22.6f, 9.4f)
                lineToRelative(-61.5f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, 3.4f, -22.6f, 9.4f)
                lineToRelative(-21.3f, 21.3f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                lineToRelative(0f, 42.7f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(2.7f, 0f)
                curveToRelative(8.5f, 0f, 16.6f, -3.4f, 22.6f, -9.4f)
                lineToRelative(29.3f, -29.3f)
                curveToRelative(6f, -6f, 9.4f, -14.1f, 9.4f, -22.6f)
                lineToRelative(0f, -18.7f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -34.7f)
                curveToRelative(0f, -8.5f, -3.4f, -16.6f, -9.4f, -22.6f)
                lineToRelative(-16f, -16f)
                curveToRelative(-4.2f, -4.2f, -6.6f, -10f, -6.6f, -16f)
                curveToRelative(0f, -12.5f, 10.1f, -22.6f, 22.6f, -22.6f)
                lineToRelative(45f, 0f)
                curveToRelative(12.4f, 0f, 22.7f, -7.1f, 28f, -17f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
            }
        }.build()
        return _EarthAfrica!!
    }

@Suppress("ObjectPropertyName")
private var _EarthAfrica: ImageVector? = null
