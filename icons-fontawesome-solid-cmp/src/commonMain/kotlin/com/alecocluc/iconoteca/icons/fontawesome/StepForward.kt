package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StepForward: ImageVector
    get() {
        if (_StepForward != null) {
            return _StepForward!!
        }
        _StepForward = ImageVector.Builder(
            name = "StepForward",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 36.8f)
                curveToRelative(12.9f, -7f, 28.7f, -6.3f, 41f, 1.8f)
                lineTo(320f, 208.1f)
                lineTo(320f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -144.1f)
                lineToRelative(-258f, 169.6f)
                curveToRelative(-12.3f, 8.1f, -28f, 8.8f, -41f, 1.8f)
                reflectiveCurveTo(0f, 454.7f, 0f, 440f)
                lineTo(0f, 72f)
                curveTo(0f, 57.3f, 8.1f, 43.8f, 21f, 36.8f)
                close()
            }
        }.build()
        return _StepForward!!
    }

@Suppress("ObjectPropertyName")
private var _StepForward: ImageVector? = null
