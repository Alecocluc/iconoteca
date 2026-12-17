package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HourglassHalf: ImageVector
    get() {
        if (_HourglassHalf != null) {
            return _HourglassHalf!!
        }
        _HourglassHalf = ImageVector.Builder(
            name = "HourglassHalf",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                reflectiveCurveTo(14.3f, 64f, 32f, 64f)
                lineToRelative(0f, 11f)
                curveToRelative(0f, 42.4f, 16.9f, 83.1f, 46.9f, 113.1f)
                lineToRelative(67.9f, 67.9f)
                lineToRelative(-67.9f, 67.9f)
                curveTo(48.9f, 353.9f, 32f, 394.6f, 32f, 437f)
                lineToRelative(0f, 11f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -11f)
                curveToRelative(0f, -42.4f, -16.9f, -83.1f, -46.9f, -113.1f)
                lineToRelative(-67.9f, -67.9f)
                lineToRelative(67.9f, -67.9f)
                curveToRelative(30f, -30f, 46.9f, -70.7f, 46.9f, -113.1f)
                lineToRelative(0f, -11f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveTo(369.7f, 0f, 352f, 0f)
                lineTo(32f, 0f)
                close()
                moveTo(96f, 75f)
                lineToRelative(0f, -11f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, 11f)
                curveToRelative(0f, 19f, -5.6f, 37.4f, -16f, 53f)
                lineTo(112f, 128f)
                curveToRelative(-10.3f, -15.6f, -16f, -34f, -16f, -53f)
                close()
                moveToRelative(16f, 309f)
                curveToRelative(3.5f, -5.3f, 7.6f, -10.3f, 12.1f, -14.9f)
                lineToRelative(67.9f, -67.9f)
                lineToRelative(67.9f, 67.9f)
                curveToRelative(4.6f, 4.6f, 8.6f, 9.6f, 12.2f, 14.9f)
                lineTo(112f, 384f)
                close()
            }
        }.build()
        return _HourglassHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHalf: ImageVector? = null
