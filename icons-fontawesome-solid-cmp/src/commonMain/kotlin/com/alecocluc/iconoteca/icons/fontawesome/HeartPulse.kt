package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeartPulse: ImageVector
    get() {
        if (_HeartPulse != null) {
            return _HeartPulse!!
        }
        _HeartPulse = ImageVector.Builder(
            name = "HeartPulse",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 107.9f)
                lineTo(241f, 87.1f)
                curveTo(216f, 52.5f, 175.9f, 32f, 133.1f, 32f)
                curveTo(59.6f, 32f, 0f, 91.6f, 0f, 165.1f)
                lineToRelative(0f, 2.6f)
                curveToRelative(0f, 23.6f, 6.2f, 48f, 16.6f, 72.3f)
                lineToRelative(106f, 0f)
                curveToRelative(3.2f, 0f, 6.1f, -1.9f, 7.4f, -4.9f)
                lineToRelative(31.8f, -76.3f)
                curveToRelative(3.7f, -8.8f, 12.3f, -14.6f, 21.8f, -14.8f)
                reflectiveCurveToRelative(18.3f, 5.4f, 22.2f, 14.1f)
                lineToRelative(51.3f, 113.9f)
                lineToRelative(41.4f, -82.8f)
                curveToRelative(4.1f, -8.1f, 12.4f, -13.3f, 21.5f, -13.3f)
                reflectiveCurveToRelative(17.4f, 5.1f, 21.5f, 13.3f)
                lineToRelative(23.2f, 46.3f)
                curveToRelative(1.4f, 2.7f, 4.1f, 4.4f, 7.2f, 4.4f)
                lineToRelative(123.6f, 0f)
                curveToRelative(10.5f, -24.3f, 16.6f, -48.7f, 16.6f, -72.3f)
                lineToRelative(0f, -2.6f)
                curveTo(512f, 91.6f, 452.4f, 32f, 378.9f, 32f)
                curveTo(336.2f, 32f, 296f, 52.5f, 271f, 87.1f)
                lineToRelative(-15f, 20.7f)
                close()
                moveTo(469.6f, 288f)
                lineToRelative(-97.8f, 0f)
                curveToRelative(-21.2f, 0f, -40.6f, -12f, -50.1f, -31f)
                lineToRelative(-1.7f, -3.4f)
                lineToRelative(-42.5f, 85.1f)
                curveToRelative(-4.1f, 8.3f, -12.7f, 13.5f, -22f, 13.3f)
                reflectiveCurveToRelative(-17.6f, -5.7f, -21.4f, -14.1f)
                lineToRelative(-49.3f, -109.5f)
                lineToRelative(-10.5f, 25.2f)
                curveToRelative(-8.7f, 20.9f, -29.1f, 34.5f, -51.7f, 34.5f)
                lineToRelative(-80.2f, 0f)
                curveToRelative(47.2f, 73.8f, 123f, 141.7f, 170.4f, 177.9f)
                curveToRelative(12.4f, 9.4f, 27.6f, 14.1f, 43.1f, 14.1f)
                reflectiveCurveToRelative(30.8f, -4.6f, 43.1f, -14.1f)
                curveTo(346.6f, 429.7f, 422.4f, 361.8f, 469.6f, 288f)
                close()
            }
        }.build()
        return _HeartPulse!!
    }

@Suppress("ObjectPropertyName")
private var _HeartPulse: ImageVector? = null
