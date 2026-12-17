package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HourglassEnd: ImageVector
    get() {
        if (_HourglassEnd != null) {
            return _HourglassEnd!!
        }
        _HourglassEnd = ImageVector.Builder(
            name = "HourglassEnd",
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
                curveToRelative(0f, 25.5f, -10.1f, 49.9f, -28.1f, 67.9f)
                lineToRelative(-67.9f, 67.9f)
                lineToRelative(-67.9f, -67.9f)
                curveTo(106.1f, 124.9f, 96f, 100.4f, 96f, 75f)
                close()
            }
        }.build()
        return _HourglassEnd!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassEnd: ImageVector? = null
