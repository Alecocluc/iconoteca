package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MarsStrokeRight: ImageVector
    get() {
        if (_MarsStrokeRight != null) {
            return _MarsStrokeRight!!
        }
        _MarsStrokeRight = ImageVector.Builder(
            name = "MarsStrokeRight",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320.5f, 256f)
                arcToRelative(112f, 112f, 0f, true, false, -224f, 0f)
                arcToRelative(112f, 112f, 0f, true, false, 224f, 0f)
                close()
                moveTo(208.5f, 80f)
                curveToRelative(86.3f, 0f, 158.1f, 62.1f, 173.1f, 144.1f)
                curveToRelative(1f, -0.1f, 1.9f, -0.1f, 2.9f, -0.1f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(61.4f, 0f)
                lineToRelative(-22.4f, -28f)
                curveToRelative(-11f, -13.8f, -8.8f, -33.9f, 5f, -45f)
                reflectiveCurveToRelative(33.9f, -8.8f, 45f, 5f)
                lineToRelative(64f, 80f)
                curveToRelative(9.3f, 11.7f, 9.3f, 28.3f, 0f, 40f)
                lineToRelative(-64f, 80f)
                curveToRelative(-11f, 13.8f, -31.2f, 16f, -45f, 5f)
                reflectiveCurveToRelative(-16f, -31.2f, -5f, -45f)
                lineToRelative(22.4f, -28f)
                lineToRelative(-61.4f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-16f, 0f)
                curveToRelative(-1f, 0f, -1.9f, 0f, -2.9f, -0.1f)
                curveToRelative(-15f, 82f, -86.8f, 144.1f, -173.1f, 144.1f)
                curveToRelative(-97.2f, 0f, -176f, -78.8f, -176f, -176f)
                reflectiveCurveToRelative(78.8f, -176f, 176f, -176f)
                close()
            }
        }.build()
        return _MarsStrokeRight!!
    }

@Suppress("ObjectPropertyName")
private var _MarsStrokeRight: ImageVector? = null
