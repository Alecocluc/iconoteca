package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StepBackward: ImageVector
    get() {
        if (_StepBackward != null) {
            return _StepBackward!!
        }
        _StepBackward = ImageVector.Builder(
            name = "StepBackward",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(363f, 36.8f)
                curveToRelative(-12.9f, -7f, -28.7f, -6.3f, -41f, 1.8f)
                lineTo(64f, 208.1f)
                lineTo(64f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 46.3f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -144.1f)
                lineToRelative(258f, 169.6f)
                curveToRelative(12.3f, 8.1f, 28f, 8.8f, 41f, 1.8f)
                reflectiveCurveToRelative(21f, -20.5f, 21f, -35.2f)
                lineToRelative(0f, -368f)
                curveToRelative(0f, -14.7f, -8.1f, -28.2f, -21f, -35.2f)
                close()
            }
        }.build()
        return _StepBackward!!
    }

@Suppress("ObjectPropertyName")
private var _StepBackward: ImageVector? = null
