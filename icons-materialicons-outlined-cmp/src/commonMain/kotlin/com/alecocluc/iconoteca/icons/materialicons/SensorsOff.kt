package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SensorsOff: ImageVector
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
                moveTo(8.14f, 10.96f)
                curveToRelative(-0.09f, 0.33f, -0.14f, 0.68f, -0.14f, 1.04f)
                curveToRelative(0f, 1.1f, 0.45f, 2.1f, 1.17f, 2.83f)
                lineToRelative(-1.42f, 1.42f)
                arcTo(6.018f, 6.018f, 0f, false, true, 6f, 12f)
                curveToRelative(0f, -0.93f, 0.21f, -1.8f, 0.58f, -2.59f)
                lineTo(5.11f, 7.94f)
                arcTo(7.897f, 7.897f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 2.21f, 0.9f, 4.21f, 2.35f, 5.65f)
                lineToRelative(-1.42f, 1.42f)
                arcTo(9.969f, 9.969f, 0f, false, true, 2f, 12f)
                curveToRelative(0f, -2.04f, 0.61f, -3.93f, 1.66f, -5.51f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(8.14f, 10.96f)
                close()
                moveToRelative(9.28f, 3.63f)
                curveToRelative(0.37f, -0.79f, 0.58f, -1.66f, 0.58f, -2.59f)
                curveToRelative(0f, -1.66f, -0.67f, -3.16f, -1.76f, -4.24f)
                lineToRelative(-1.42f, 1.42f)
                arcToRelative(3.951f, 3.951f, 0f, false, true, 1.04f, 3.86f)
                lineToRelative(1.56f, 1.55f)
                close()
                moveTo(20f, 12f)
                curveToRelative(0f, 1.48f, -0.4f, 2.87f, -1.11f, 4.06f)
                lineToRelative(1.45f, 1.45f)
                arcTo(9.91f, 9.91f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -2.76f, -1.12f, -5.26f, -2.93f, -7.07f)
                lineToRelative(-1.42f, 1.42f)
                arcTo(7.94f, 7.94f, 0f, false, true, 20f, 12f)
                close()
            }
        }.build()
        return _SensorsOff!!
    }

@Suppress("ObjectPropertyName")
private var _SensorsOff: ImageVector? = null
