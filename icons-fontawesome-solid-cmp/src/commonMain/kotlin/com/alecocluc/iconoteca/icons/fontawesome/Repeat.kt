package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Repeat: ImageVector
    get() {
        if (_Repeat != null) {
            return _Repeat!!
        }
        _Repeat = ImageVector.Builder(
            name = "Repeat",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(470.6f, 118.6f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-64f, -64f)
                curveToRelative(-9.2f, -9.2f, -22.9f, -11.9f, -34.9f, -6.9f)
                reflectiveCurveTo(352f, 19.1f, 352f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-160f, 0f)
                curveTo(86f, 64f, 0f, 150f, 0f, 256f)
                curveTo(0f, 273.7f, 14.3f, 288f, 32f, 288f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 12.9f, 7.8f, 24.6f, 19.8f, 29.6f)
                reflectiveCurveToRelative(25.7f, 2.2f, 34.9f, -6.9f)
                lineToRelative(64f, -64f)
                close()
                moveTo(41.4f, 393.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(64f, 64f)
                curveToRelative(9.2f, 9.2f, 22.9f, 11.9f, 34.9f, 6.9f)
                reflectiveCurveTo(160f, 492.9f, 160f, 480f)
                lineToRelative(0f, -32f)
                lineToRelative(160f, 0f)
                curveToRelative(106f, 0f, 192f, -86f, 192f, -192f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                lineToRelative(-160f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -12.9f, -7.8f, -24.6f, -19.8f, -29.6f)
                reflectiveCurveToRelative(-25.7f, -2.2f, -34.9f, 6.9f)
                lineToRelative(-64f, 64f)
                close()
            }
        }.build()
        return _Repeat!!
    }

@Suppress("ObjectPropertyName")
private var _Repeat: ImageVector? = null
