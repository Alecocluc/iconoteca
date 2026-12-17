package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FootballBall: ImageVector
    get() {
        if (_FootballBall != null) {
            return _FootballBall!!
        }
        _FootballBall = ImageVector.Builder(
            name = "FootballBall",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261.1f, 22.6f)
                curveToRelative(-89f, 18f, -150.5f, 63.4f, -190f, 123.9f)
                curveToRelative(-23.3f, 35.6f, -38.1f, 75.3f, -46.7f, 115.5f)
                lineTo(251.9f, 489.4f)
                curveToRelative(89f, -18f, 150.5f, -63.4f, 190.1f, -123.9f)
                curveToRelative(23.3f, -35.6f, 38.1f, -75.3f, 46.7f, -115.5f)
                lineTo(261.1f, 22.6f)
                close()
                moveToRelative(236f, 168.1f)
                curveToRelative(3.2f, -42.3f, 0.7f, -83.3f, -4.8f, -118.7f)
                curveToRelative(-4.4f, -27.8f, -26.8f, -48f, -53.1f, -51.6f)
                curveToRelative(-43f, -5.9f, -82.2f, -7.5f, -117.8f, -5.4f)
                lineTo(497.1f, 190.6f)
                close()
                moveTo(191.7f, 497.1f)
                lineTo(15.9f, 321.4f)
                curveToRelative(-3.2f, 42.3f, -0.7f, 83.3f, 4.8f, 118.7f)
                curveToRelative(4.4f, 27.8f, 26.8f, 48f, 53.1f, 51.6f)
                curveToRelative(43f, 5.9f, 82.2f, 7.5f, 117.8f, 5.4f)
                close()
                moveTo(271.5f, 143f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(64f, 64f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                close()
                moveToRelative(-64f, 64f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(64f, 64f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                close()
                moveToRelative(-64f, 64f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(64f, 64f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                close()
            }
        }.build()
        return _FootballBall!!
    }

@Suppress("ObjectPropertyName")
private var _FootballBall: ImageVector? = null
