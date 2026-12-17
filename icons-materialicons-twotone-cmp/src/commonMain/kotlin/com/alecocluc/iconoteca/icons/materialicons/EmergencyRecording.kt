package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EmergencyRecording: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                close()
                moveToRelative(11f, 7.73f)
                lineToRelative(-1f, 1.73f)
                lineToRelative(-3f, -1.73f)
                verticalLineTo(17f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3.27f)
                lineToRelative(-3f, 1.73f)
                lineToRelative(-1f, -1.73f)
                lineTo(8f, 12f)
                lineToRelative(-3f, -1.73f)
                lineToRelative(1f, -1.73f)
                lineToRelative(3f, 1.73f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.27f)
                lineToRelative(3f, -1.73f)
                lineToRelative(1f, 1.73f)
                lineTo(12f, 12f)
                lineToRelative(3f, 1.73f)
                close()
            }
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
                lineToRelative(4f, 3.98f)
                verticalLineToRelative(-11f)
                lineToRelative(-4f, 3.98f)
                close()
                moveTo(16f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-4f, -6f)
                lineToRelative(3f, 1.73f)
                lineToRelative(-1f, 1.73f)
                lineToRelative(-3f, -1.73f)
                verticalLineTo(17f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3.27f)
                lineToRelative(-3f, 1.73f)
                lineToRelative(-1f, -1.73f)
                lineTo(8f, 12f)
                lineToRelative(-3f, -1.73f)
                lineToRelative(1f, -1.73f)
                lineToRelative(3f, 1.73f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.27f)
                lineToRelative(3f, -1.73f)
                lineToRelative(1f, 1.73f)
                lineTo(12f, 12f)
                close()
            }
        }.build()
        return _EmergencyRecording!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyRecording: ImageVector? = null
