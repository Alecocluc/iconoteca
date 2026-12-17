package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DrumSteelpan: ImageVector
    get() {
        if (_DrumSteelpan != null) {
            return _DrumSteelpan!!
        }
        _DrumSteelpan = ImageVector.Builder(
            name = "DrumSteelpan",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 32f)
                curveToRelative(159.1f, 0f, 288f, 48f, 288f, 128f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 80f, -128.9f, 128f, -288f, 128f)
                reflectiveCurveTo(0f, 432f, 0f, 352f)
                lineTo(0f, 160f)
                curveTo(0f, 80f, 128.9f, 32f, 288f, 32f)
                close()
                moveTo(528f, 160f)
                curveToRelative(0f, -9.9f, -8f, -29.9f, -55f, -49.8f)
                curveToRelative(-18.6f, -7.9f, -40.9f, -14.4f, -66f, -19.4f)
                lineToRelative(-27.8f, 43.6f)
                curveToRelative(-7.3f, 11.5f, -11.2f, 24.8f, -11.2f, 38.4f)
                curveToRelative(0f, 17.5f, 6.4f, 34.4f, 18.1f, 47.5f)
                lineToRelative(9.8f, 11f)
                curveToRelative(29.8f, -5.2f, 55.9f, -12.5f, 77.2f, -21.5f)
                curveToRelative(47.1f, -19.9f, 55f, -39.9f, 55f, -49.8f)
                close()
                moveTo(349.2f, 237.3f)
                curveToRelative(-8f, -26.2f, -32.4f, -45.3f, -61.2f, -45.3f)
                reflectiveCurveToRelative(-53.3f, 19.1f, -61.2f, 45.3f)
                curveToRelative(19.4f, 1.7f, 39.9f, 2.7f, 61.2f, 2.7f)
                reflectiveCurveToRelative(41.8f, -0.9f, 61.2f, -2.7f)
                close()
                moveTo(169f, 90.8f)
                curveToRelative(-25.2f, 5f, -47.4f, 11.6f, -66f, 19.4f)
                curveToRelative(-47.1f, 19.9f, -55f, 39.9f, -55f, 49.8f)
                reflectiveCurveToRelative(8f, 29.9f, 55f, 49.8f)
                curveToRelative(21.3f, 9f, 47.4f, 16.3f, 77.2f, 21.5f)
                lineToRelative(9.8f, -11f)
                curveToRelative(11.6f, -13.1f, 18.1f, -30f, 18.1f, -47.5f)
                curveToRelative(0f, -13.6f, -3.9f, -26.9f, -11.2f, -38.4f)
                lineTo(169f, 90.8f)
                close()
                moveToRelative(56.3f, -8f)
                curveToRelative(-0.9f, 4.3f, -1.4f, 8.7f, -1.4f, 13.2f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                curveToRelative(0f, -4.5f, -0.5f, -9f, -1.4f, -13.2f)
                curveToRelative(-19.8f, -1.8f, -40.8f, -2.8f, -62.6f, -2.8f)
                reflectiveCurveToRelative(-42.8f, 1f, -62.6f, 2.8f)
                close()
            }
        }.build()
        return _DrumSteelpan!!
    }

@Suppress("ObjectPropertyName")
private var _DrumSteelpan: ImageVector? = null
