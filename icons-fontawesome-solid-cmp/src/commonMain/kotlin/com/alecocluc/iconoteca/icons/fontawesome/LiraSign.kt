package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LiraSign: ImageVector
    get() {
        if (_LiraSign != null) {
            return _LiraSign!!
        }
        _LiraSign = ImageVector.Builder(
            name = "LiraSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84.9f, 256f)
                lineToRelative(-28.4f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(11.6f, 0f)
                curveTo(53.2f, 124.7f, 116.8f, 42f, 207.6f, 42f)
                lineToRelative(8.2f, 0f)
                curveToRelative(33.6f, 0f, 66.2f, 11.3f, 92.5f, 32.2f)
                lineToRelative(16.1f, 12.7f)
                curveToRelative(13.9f, 11f, 16.2f, 31.1f, 5.2f, 45f)
                reflectiveCurveToRelative(-31.1f, 16.2f, -45f, 5.2f)
                lineToRelative(-16.1f, -12.7f)
                curveToRelative(-15f, -11.9f, -33.6f, -18.4f, -52.8f, -18.4f)
                lineToRelative(-8.2f, 0f)
                curveToRelative(-53.8f, 0f, -90.1f, 52.9f, -73.5f, 102f)
                lineToRelative(162.4f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-145.1f, 0f)
                curveToRelative(2.3f, 10.6f, 3.6f, 21.3f, 3.9f, 32f)
                lineToRelative(141.2f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(150f, 336f)
                curveToRelative(-4.8f, 18.6f, -12.6f, 36.5f, -23.6f, 52.9f)
                lineToRelative(-18.1f, 27.1f)
                lineToRelative(212.2f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-272f, 0f)
                curveToRelative(-11.8f, 0f, -22.6f, -6.5f, -28.2f, -16.9f)
                reflectiveCurveToRelative(-5f, -23f, 1.6f, -32.9f)
                lineToRelative(51.2f, -76.8f)
                curveToRelative(3.7f, -5.6f, 6.9f, -11.4f, 9.4f, -17.4f)
                lineToRelative(-26f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(34.8f, 0f)
                curveToRelative(-0.5f, -10.8f, -2.6f, -21.6f, -6.4f, -32f)
                close()
            }
        }.build()
        return _LiraSign!!
    }

@Suppress("ObjectPropertyName")
private var _LiraSign: ImageVector? = null
