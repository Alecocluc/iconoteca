package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GlobeAmericas: ImageVector
    get() {
        if (_GlobeAmericas != null) {
            return _GlobeAmericas!!
        }
        _GlobeAmericas = ImageVector.Builder(
            name = "GlobeAmericas",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(55.7f, 199.7f)
                lineToRelative(30.9f, 30.9f)
                curveToRelative(6f, 6f, 14.1f, 9.4f, 22.6f, 9.4f)
                lineToRelative(21.5f, 0f)
                curveToRelative(8.5f, 0f, 16.6f, 3.4f, 22.6f, 9.4f)
                lineToRelative(29.3f, 29.3f)
                curveToRelative(6f, 6f, 9.4f, 14.1f, 9.4f, 22.6f)
                lineToRelative(0f, 37.5f)
                curveToRelative(0f, 8.5f, 3.4f, 16.6f, 9.4f, 22.6f)
                lineToRelative(13.3f, 13.3f)
                curveToRelative(6f, 6f, 9.4f, 14.1f, 9.4f, 22.6f)
                lineToRelative(0f, 18.7f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -2.7f)
                curveToRelative(0f, -8.5f, 3.4f, -16.6f, 9.4f, -22.6f)
                lineToRelative(45.3f, -45.3f)
                curveToRelative(6f, -6f, 9.4f, -14.1f, 9.4f, -22.6f)
                lineToRelative(0f, -34.7f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-82.7f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, -3.4f, -22.6f, -9.4f)
                lineToRelative(-16f, -16f)
                curveToRelative(-4.2f, -4.2f, -6.6f, -10f, -6.6f, -16f)
                curveToRelative(0f, -12.5f, 10.1f, -22.6f, 22.6f, -22.6f)
                lineToRelative(34.7f, 0f)
                curveToRelative(12.5f, 0f, 22.6f, -10.1f, 22.6f, -22.6f)
                curveToRelative(0f, -6f, -2.4f, -11.8f, -6.6f, -16f)
                lineToRelative(-19.7f, -19.7f)
                curveTo(242f, 130f, 240f, 125.1f, 240f, 120f)
                reflectiveCurveToRelative(2f, -10f, 5.7f, -13.7f)
                lineToRelative(17.3f, -17.3f)
                curveToRelative(5.8f, -5.8f, 9.1f, -13.7f, 9.1f, -21.9f)
                curveToRelative(0f, -7.2f, -2.4f, -13.7f, -6.4f, -18.9f)
                curveToRelative(-3.2f, -0.1f, -6.4f, -0.2f, -9.6f, -0.2f)
                curveToRelative(-95.4f, 0f, -175.7f, 64.2f, -200.3f, 151.7f)
                close()
                moveTo(464f, 256f)
                curveToRelative(0f, -34.6f, -8.4f, -67.2f, -23.4f, -95.8f)
                curveToRelative(-6.4f, 0.9f, -12.7f, 3.9f, -17.9f, 9.1f)
                lineToRelative(-13.4f, 13.4f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                lineToRelative(0f, 34.7f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(24.1f, 0f)
                curveToRelative(2.5f, 0f, 5f, -0.3f, 7.3f, -0.8f)
                curveToRelative(0.4f, -5f, 0.5f, -10.1f, 0.5f, -15.2f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
            }
        }.build()
        return _GlobeAmericas!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeAmericas: ImageVector? = null
