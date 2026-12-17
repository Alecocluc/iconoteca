package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Speakap: ImageVector
    get() {
        if (_Speakap != null) {
            return _Speakap!!
        }
        _Speakap = ImageVector.Builder(
            name = "Speakap",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64.4f, 391.8f)
                curveTo(-15f, 303.6f, -7.6f, 167.4f, 81.1f, 87.6f)
                reflectiveCurveToRelative(224.8f, -73f, 304.2f, 15.2f)
                reflectiveCurveToRelative(72f, 224.4f, -16.6f, 304.1f)
                curveToRelative(-18.7f, 16.9f, 64f, 43.1f, 42f, 52.3f)
                curveToRelative(-82.1f, 34.2f, -253.9f, 35f, -346.2f, -67.5f)
                lineToRelative(0f, 0f)
                close()
                moveTo(277.7f, 180.2f)
                lineToRelative(38.5f, -40.9f)
                curveToRelative(-9.6f, -8.9f, -32f, -26.8f, -76.2f, -27.6f)
                curveToRelative(-52.3f, -0.9f, -95.9f, 28.3f, -96.8f, 80f)
                curveToRelative(-0.2f, 11.3f, 0.3f, 36.7f, 29.4f, 54.8f)
                curveToRelative(34.5f, 21.4f, 86.5f, 21.5f, 86f, 52.3f)
                curveToRelative(-0.4f, 21.3f, -26.4f, 25.8f, -38.6f, 25.6f)
                curveToRelative(-3f, 0f, -30.2f, -0.5f, -47.6f, -24.6f)
                lineToRelative(-40f, 42.6f)
                curveToRelative(28.2f, 27f, 59f, 32.6f, 83.5f, 33f)
                curveToRelative(10.2f, 0.2f, 96.4f, 0.3f, 97.8f, -81f)
                curveToRelative(0.3f, -15.8f, -2.1f, -39.7f, -28.9f, -56.6f)
                curveToRelative(-34.4f, -21.6f, -85f, -19.4f, -84.4f, -49.7f)
                curveToRelative(0.4f, -23.3f, 31f, -25.4f, 37.5f, -25.3f)
                curveToRelative(0.4f, 0f, 26.6f, 0.3f, 39.6f, 17.4f)
                lineToRelative(0f, 0f)
                close()
            }
        }.build()
        return _Speakap!!
    }

@Suppress("ObjectPropertyName")
private var _Speakap: ImageVector? = null
