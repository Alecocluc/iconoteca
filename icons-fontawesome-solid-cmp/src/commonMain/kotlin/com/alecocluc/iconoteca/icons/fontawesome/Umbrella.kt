package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Umbrella: ImageVector
    get() {
        if (_Umbrella != null) {
            return _Umbrella!!
        }
        _Umbrella = ImageVector.Builder(
            name = "Umbrella",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, -32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 2f)
                curveToRelative(126.3f, 15.7f, 224f, 123.5f, 224f, 254f)
                curveToRelative(0f, 3.8f, -0.1f, 7.5f, -0.2f, 11.3f)
                curveToRelative(-0.3f, 6.9f, -5f, 12.8f, -11.7f, 14.7f)
                reflectiveCurveToRelative(-13.8f, -0.7f, -17.6f, -6.5f)
                curveToRelative(-14.4f, -21.4f, -38.8f, -35.5f, -66.5f, -35.5f)
                curveToRelative(-29.3f, 0f, -54.9f, 15.7f, -68.9f, 39.3f)
                curveToRelative(-2.7f, 4.6f, -7.6f, 7.6f, -13f, 7.8f)
                reflectiveCurveToRelative(-10.5f, -2.2f, -13.7f, -6.5f)
                curveToRelative(-14.6f, -19.8f, -38f, -32.6f, -64.5f, -32.6f)
                reflectiveCurveToRelative(-49.9f, 12.8f, -64.5f, 32.6f)
                curveToRelative(-3.2f, 4.3f, -8.3f, 6.8f, -13.7f, 6.5f)
                reflectiveCurveToRelative(-10.2f, -3.2f, -13f, -7.8f)
                curveToRelative(-14f, -23.6f, -39.6f, -39.3f, -68.9f, -39.3f)
                curveToRelative(-27.7f, 0f, -52.1f, 14.1f, -66.5f, 35.5f)
                curveToRelative(-3.9f, 5.7f, -11f, 8.4f, -17.6f, 6.5f)
                reflectiveCurveTo(0.5f, 274.2f, 0.2f, 267.3f)
                curveTo(0.1f, 263.5f, 0f, 259.8f, 0f, 256f)
                curveTo(0f, 125.5f, 97.7f, 17.7f, 224f, 2f)
                lineToRelative(0f, -2f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(32f, 360f)
                lineToRelative(0f, 102.6f)
                curveToRelative(0f, 45f, -36.5f, 81.4f, -81.4f, 81.4f)
                curveToRelative(-30.8f, 0f, -59f, -17.4f, -72.8f, -45f)
                lineToRelative(-2.3f, -4.7f)
                curveToRelative(-7.9f, -15.8f, -1.5f, -35f, 14.3f, -42.9f)
                reflectiveCurveToRelative(35f, -1.5f, 42.9f, 14.3f)
                lineToRelative(2.3f, 4.7f)
                curveToRelative(3f, 5.9f, 9f, 9.6f, 15.6f, 9.6f)
                curveToRelative(9.6f, 0f, 17.4f, -7.8f, 17.4f, -17.4f)
                lineTo(224f, 328f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
