package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SensorsOff: ImageVector
    get() {
        if (_SensorsOff != null) {
            return _SensorsOff!!
        }
        _SensorsOff = ImageVector.Builder(
            name = "SensorsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.68f, 18.32f)
                curveToRelative(-0.42f, 0.42f, -1.12f, 0.39f, -1.5f, -0.08f)
                arcTo(9.998f, 9.998f, 0f, false, true, 2f, 12f)
                curveToRelative(0f, -2.04f, 0.61f, -3.93f, 1.66f, -5.51f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(8.14f, 10.96f)
                curveToRelative(-0.09f, 0.33f, -0.14f, 0.68f, -0.14f, 1.04f)
                curveToRelative(0f, 0.8f, 0.24f, 1.55f, 0.64f, 2.17f)
                curveToRelative(0.27f, 0.41f, 0.24f, 0.94f, -0.1f, 1.29f)
                curveToRelative(-0.43f, 0.43f, -1.17f, 0.4f, -1.51f, -0.11f)
                arcTo(5.926f, 5.926f, 0f, false, true, 6f, 12f)
                curveToRelative(0f, -0.93f, 0.21f, -1.8f, 0.58f, -2.59f)
                lineTo(5.11f, 7.94f)
                arcTo(7.897f, 7.897f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 1.89f, 0.66f, 3.63f, 1.76f, 5f)
                curveToRelative(0.32f, 0.39f, 0.28f, 0.96f, -0.08f, 1.32f)
                close()
                moveToRelative(9.78f, -9.78f)
                curveToRelative(-0.35f, 0.35f, -0.37f, 0.88f, -0.11f, 1.29f)
                arcToRelative(3.931f, 3.931f, 0f, false, true, 0.51f, 3.21f)
                lineToRelative(1.55f, 1.55f)
                arcToRelative(5.982f, 5.982f, 0f, false, false, -0.44f, -5.95f)
                curveToRelative(-0.34f, -0.5f, -1.07f, -0.54f, -1.51f, -0.1f)
                close()
                moveToRelative(2.86f, -2.86f)
                curveToRelative(-0.36f, 0.36f, -0.4f, 0.92f, -0.08f, 1.32f)
                arcTo(7.963f, 7.963f, 0f, false, true, 20f, 12f)
                curveToRelative(0f, 1.48f, -0.4f, 2.87f, -1.11f, 4.06f)
                lineToRelative(1.45f, 1.45f)
                arcTo(9.91f, 9.91f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -2.36f, -0.82f, -4.53f, -2.18f, -6.24f)
                curveToRelative(-0.38f, -0.47f, -1.08f, -0.5f, -1.5f, -0.08f)
                close()
            }
        }.build()
        return _SensorsOff!!
    }

@Suppress("ObjectPropertyName")
private var _SensorsOff: ImageVector? = null
