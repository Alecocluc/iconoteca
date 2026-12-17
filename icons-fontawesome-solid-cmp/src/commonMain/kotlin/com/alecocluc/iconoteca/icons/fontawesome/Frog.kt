package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Frog: ImageVector
    get() {
        if (_Frog != null) {
            return _Frog!!
        }
        _Frog = ImageVector.Builder(
            name = "Frog",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 32f)
                curveToRelative(41.7f, 0f, 75.9f, 31.8f, 79.7f, 72.5f)
                lineToRelative(85.6f, 26.3f)
                curveToRelative(25.4f, 7.8f, 42.8f, 31.3f, 42.8f, 57.9f)
                curveToRelative(0f, 21.8f, -11.7f, 41.9f, -30.7f, 52.7f)
                lineToRelative(-144.5f, 82.1f)
                lineToRelative(92.5f, 92.5f)
                lineToRelative(50.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, -3.4f, -22.6f, -9.4f)
                lineTo(346.9f, 360.2f)
                curveToRelative(11.7f, -36f, 3.2f, -77.1f, -25.4f, -105.7f)
                curveToRelative(-40.6f, -40.6f, -106.3f, -40.6f, -146.9f, -0.1f)
                lineTo(101f, 324.4f)
                curveToRelative(-6.4f, 6.1f, -6.7f, 16.2f, -0.6f, 22.6f)
                reflectiveCurveToRelative(16.2f, 6.6f, 22.6f, 0.6f)
                lineToRelative(73.8f, -70.2f)
                lineToRelative(0.1f, -0.1f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(3.5f, -3.5f, 7.3f, -6.6f, 11.3f, -9.2f)
                curveToRelative(27.9f, -18.5f, 65.9f, -15.4f, 90.5f, 9.2f)
                curveToRelative(24.7f, 24.7f, 27.7f, 62.9f, 9f, 90.9f)
                curveToRelative(-2.6f, 3.8f, -5.6f, 7.5f, -9f, 10.9f)
                lineTo(261.8f, 416f)
                lineTo(352f, 416f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(64f, 480f)
                curveTo(28.7f, 480f, 0f, 451.3f, 0f, 416f)
                curveTo(0f, 249.6f, 127f, 112.9f, 289.3f, 97.5f)
                curveTo(296.2f, 60.2f, 328.8f, 32f, 368f, 32f)
                close()
                moveToRelative(0f, 104f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _Frog!!
    }

@Suppress("ObjectPropertyName")
private var _Frog: ImageVector? = null
