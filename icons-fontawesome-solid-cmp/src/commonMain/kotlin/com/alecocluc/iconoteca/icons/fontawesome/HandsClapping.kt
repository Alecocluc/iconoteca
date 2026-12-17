package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandsClapping: ImageVector
    get() {
        if (_HandsClapping != null) {
            return _HandsClapping!!
        }
        _HandsClapping = ImageVector.Builder(
            name = "HandsClapping",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344f, 8f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveTo(344f, -5.3f, 344f, 8f)
                close()
                moveTo(220f, 10.7f)
                lineToRelative(32f, 48f)
                curveToRelative(7.4f, 11f, 4.4f, 25.9f, -6.7f, 33.3f)
                reflectiveCurveToRelative(-25.9f, 4.4f, -33.3f, -6.7f)
                lineToRelative(-32f, -48f)
                curveToRelative(-7.4f, -11f, -4.4f, -25.9f, 6.7f, -33.3f)
                reflectiveCurveTo(212.6f, -0.3f, 220f, 10.7f)
                close()
                moveTo(135f, 119f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineTo(292.7f, 242.7f)
                curveToRelative(10.1f, 10.1f, 27.3f, 2.9f, 27.3f, -11.3f)
                lineToRelative(0f, -39.4f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 153.6f)
                curveToRelative(0f, 57.1f, -30f, 110f, -78.9f, 139.4f)
                curveToRelative(-64f, 38.4f, -145.8f, 28.3f, -198.5f, -24.4f)
                lineTo(7f, 361f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(53f, 53f)
                curveToRelative(6.1f, 6.1f, 16f, 6.1f, 22.1f, 0f)
                reflectiveCurveToRelative(6.1f, -16f, 0f, -22.1f)
                lineTo(23f, 265f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(93f, 93f)
                curveToRelative(6.1f, 6.1f, 16f, 6.1f, 22.1f, 0f)
                reflectiveCurveToRelative(6.1f, -16f, 0f, -22.1f)
                lineTo(55f, 185f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(117f, 117f)
                curveToRelative(6.1f, 6.1f, 16f, 6.1f, 22.1f, 0f)
                reflectiveCurveToRelative(6.1f, -16f, 0f, -22.1f)
                lineToRelative(-93f, -93f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                close()
                moveTo(433.1f, 484.9f)
                curveToRelative(-24.2f, 14.5f, -50.9f, 22.1f, -77.7f, 23.1f)
                curveToRelative(48.1f, -39.6f, 76.6f, -99f, 76.6f, -162.4f)
                lineToRelative(0f, -98.1f)
                curveToRelative(8.2f, -0.1f, 16f, -6.4f, 16f, -16f)
                lineToRelative(0f, -39.4f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 153.6f)
                curveToRelative(0f, 57.1f, -30f, 110f, -78.9f, 139.4f)
                close()
                moveTo(453.3f, 4f)
                curveToRelative(11f, 7.4f, 14f, 22.3f, 6.7f, 33.3f)
                lineToRelative(-32f, 48f)
                curveToRelative(-7.4f, 11f, -22.3f, 14f, -33.3f, 6.7f)
                reflectiveCurveToRelative(-14f, -22.3f, -6.7f, -33.3f)
                lineToRelative(32f, -48f)
                curveToRelative(7.4f, -11f, 22.3f, -14f, 33.3f, -6.7f)
                close()
            }
        }.build()
        return _HandsClapping!!
    }

@Suppress("ObjectPropertyName")
private var _HandsClapping: ImageVector? = null
