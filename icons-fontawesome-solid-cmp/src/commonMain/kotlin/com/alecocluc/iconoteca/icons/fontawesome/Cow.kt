package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cow: ImageVector
    get() {
        if (_Cow != null) {
            return _Cow!!
        }
        _Cow = ImageVector.Builder(
            name = "Cow",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 224f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -88.2f)
                curveToRelative(9.9f, 6.6f, 20.6f, 12f, 32f, 16.1f)
                lineToRelative(0f, 24.2f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -16.9f)
                curveToRelative(5.3f, 0.6f, 10.6f, 0.9f, 16f, 0.9f)
                reflectiveCurveToRelative(10.7f, -0.3f, 16f, -0.9f)
                lineToRelative(0f, 16.9f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -24.2f)
                curveToRelative(11.4f, -4f, 22.1f, -9.4f, 32f, -16.1f)
                lineToRelative(0f, 88.2f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                lineToRelative(32f, 32f)
                lineToRelative(0f, 49.5f)
                curveToRelative(0f, 9.5f, 2.8f, 18.7f, 8.1f, 26.6f)
                lineTo(530f, 427f)
                curveToRelative(8.8f, 13.1f, 23.5f, 21f, 39.3f, 21f)
                curveToRelative(22.5f, 0f, 41.9f, -15.9f, 46.3f, -38f)
                lineToRelative(20.3f, -101.6f)
                curveToRelative(2.6f, -13f, -0.3f, -26.5f, -8f, -37.3f)
                lineToRelative(-3.9f, -5.5f)
                lineToRelative(0f, -81.6f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 14.4f)
                lineToRelative(-52.9f, -74.1f)
                curveTo(496f, 86.5f, 452.4f, 64f, 405.9f, 64f)
                lineTo(144f, 64f)
                curveTo(77.7f, 64f, 24f, 117.7f, 24f, 184f)
                lineToRelative(0f, 54f)
                curveTo(9.4f, 249.8f, 0f, 267.8f, 0f, 288f)
                lineToRelative(0f, 17.6f)
                curveToRelative(0f, 8f, 6.4f, 14.4f, 14.4f, 14.4f)
                curveToRelative(31.8f, 0f, 57.6f, -25.8f, 57.6f, -57.6f)
                lineTo(72f, 184f)
                curveToRelative(0f, -24.3f, 12.1f, -45.8f, 30.5f, -58.9f)
                curveToRelative(-4.2f, 10.8f, -6.5f, 22.6f, -6.5f, 34.9f)
                lineToRelative(0f, 64f)
                close()
                moveTo(560f, 336f)
                arcToRelative(16f, 16f, 0f, true, true, 32f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -32f, 0f)
                close()
                moveTo(166.6f, 166.6f)
                curveToRelative(-4.2f, -4.2f, -6.6f, -10f, -6.6f, -16f)
                curveToRelative(0f, -12.5f, 10.1f, -22.6f, 22.6f, -22.6f)
                lineToRelative(178.7f, 0f)
                curveToRelative(12.5f, 0f, 22.6f, 10.1f, 22.6f, 22.6f)
                curveToRelative(0f, 6f, -2.4f, 11.8f, -6.6f, 16f)
                lineToRelative(-23.4f, 23.4f)
                curveTo(332.2f, 211.8f, 302.7f, 224f, 272f, 224f)
                reflectiveCurveToRelative(-60.2f, -12.2f, -81.9f, -33.9f)
                lineToRelative(-23.4f, -23.4f)
                close()
            }
        }.build()
        return _Cow!!
    }

@Suppress("ObjectPropertyName")
private var _Cow: ImageVector? = null
