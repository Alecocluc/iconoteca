package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GuaraniSign: ImageVector
    get() {
        if (_GuaraniSign != null) {
            return _GuaraniSign!!
        }
        _GuaraniSign = ImageVector.Builder(
            name = "GuaraniSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 41.5f)
                curveTo(73.3f, 77.3f, 0f, 158.1f, 0f, 256f)
                reflectiveCurveTo(73.3f, 434.7f, 168f, 446.5f)
                lineToRelative(0f, 41.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -41.5f)
                curveToRelative(94.7f, -11.8f, 168f, -92.6f, 168f, -190.5f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-136f, 0f)
                lineToRelative(0f, -93.8f)
                curveToRelative(25.3f, 4.8f, 47.9f, 17f, 65.6f, 34.3f)
                curveToRelative(12.6f, 12.4f, 32.9f, 12.2f, 45.3f, -0.4f)
                reflectiveCurveToRelative(12.2f, -32.9f, -0.5f, -45.3f)
                curveTo(297.2f, 90.2f, 258.8f, 70.8f, 216f, 65.5f)
                lineTo(216f, 24f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveTo(168f, 130.2f)
                lineToRelative(0f, 251.5f)
                curveTo(108.8f, 370.5f, 64f, 318.5f, 64f, 256f)
                reflectiveCurveToRelative(44.8f, -114.5f, 104f, -125.8f)
                close()
                moveToRelative(48f, 251.5f)
                lineToRelative(0f, -93.8f)
                lineToRelative(100f, 0f)
                curveToRelative(-12.3f, 47.6f, -51.2f, 84.5f, -100f, 93.8f)
                close()
            }
        }.build()
        return _GuaraniSign!!
    }

@Suppress("ObjectPropertyName")
private var _GuaraniSign: ImageVector? = null
