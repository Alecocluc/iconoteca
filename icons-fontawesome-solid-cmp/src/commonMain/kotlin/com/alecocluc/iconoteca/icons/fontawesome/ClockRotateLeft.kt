package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ClockRotateLeft: ImageVector
    get() {
        if (_ClockRotateLeft != null) {
            return _ClockRotateLeft!!
        }
        _ClockRotateLeft = ImageVector.Builder(
            name = "ClockRotateLeft",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 64f)
                curveToRelative(106f, 0f, 192f, 86f, 192f, 192f)
                reflectiveCurveTo(394f, 448f, 288f, 448f)
                curveToRelative(-65.2f, 0f, -122.9f, -32.5f, -157.6f, -82.3f)
                curveToRelative(-10.1f, -14.5f, -30.1f, -18f, -44.6f, -7.9f)
                reflectiveCurveToRelative(-18f, 30.1f, -7.9f, 44.6f)
                curveTo(124.1f, 468.6f, 201f, 512f, 288f, 512f)
                curveTo(429.4f, 512f, 544f, 397.4f, 544f, 256f)
                reflectiveCurveTo(429.4f, 0f, 288f, 0f)
                curveTo(202.3f, 0f, 126.5f, 42.1f, 80f, 106.7f)
                lineTo(80f, 80f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(16f, 62.3f, 16f, 80f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(24.6f, 0f)
                curveToRelative(0.5f, 0f, 1f, 0f, 1.5f, 0f)
                lineToRelative(86f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-38.3f, 0f)
                curveTo(154.9f, 102.6f, 217f, 64f, 288f, 64f)
                close()
                moveToRelative(24f, 88f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 6.4f, 2.5f, 12.5f, 7f, 17f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-65f, -65f)
                lineToRelative(0f, -94.1f)
                close()
            }
        }.build()
        return _ClockRotateLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ClockRotateLeft: ImageVector? = null
