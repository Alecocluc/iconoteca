package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EmergencyRecording: ImageVector
    get() {
        if (_EmergencyRecording != null) {
            return _EmergencyRecording!!
        }
        _EmergencyRecording = ImageVector.Builder(
            name = "EmergencyRecording",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10.48f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4.48f)
                lineToRelative(3.15f, 3.13f)
                curveToRelative(0.31f, 0.32f, 0.85f, 0.09f, 0.85f, -0.35f)
                verticalLineTo(7.7f)
                curveToRelative(0f, -0.44f, -0.54f, -0.67f, -0.85f, -0.35f)
                lineTo(18f, 10.48f)
                close()
                moveToRelative(-3.5f, 4.12f)
                curveToRelative(-0.28f, 0.48f, -0.89f, 0.64f, -1.37f, 0.37f)
                lineTo(11f, 13.73f)
                verticalLineTo(16f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2.27f)
                lineToRelative(-2.13f, 1.23f)
                curveToRelative(-0.48f, 0.28f, -1.09f, 0.11f, -1.37f, -0.37f)
                reflectiveCurveToRelative(-0.11f, -1.09f, 0.37f, -1.37f)
                lineTo(8f, 12f)
                lineToRelative(-2.13f, -1.23f)
                curveToRelative(-0.48f, -0.28f, -0.65f, -0.89f, -0.37f, -1.37f)
                curveToRelative(0.28f, -0.48f, 0.89f, -0.64f, 1.37f, -0.37f)
                lineTo(9f, 10.27f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2.27f)
                lineToRelative(2.13f, -1.23f)
                curveToRelative(0.48f, -0.28f, 1.09f, -0.11f, 1.37f, 0.37f)
                reflectiveCurveToRelative(0.11f, 1.09f, -0.37f, 1.37f)
                lineTo(12f, 12f)
                lineToRelative(2.13f, 1.23f)
                curveToRelative(0.48f, 0.28f, 0.65f, 0.89f, 0.37f, 1.37f)
                close()
            }
        }.build()
        return _EmergencyRecording!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyRecording: ImageVector? = null
