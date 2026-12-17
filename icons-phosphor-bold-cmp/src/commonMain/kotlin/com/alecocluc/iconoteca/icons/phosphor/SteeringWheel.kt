package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SteeringWheel: ImageVector
    get() {
        if (_SteeringWheel != null) {
            return _SteeringWheel!!
        }
        _SteeringWheel = ImageVector.Builder(
            name = "SteeringWheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 144f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 144f)
                close()
                moveToRelative(92f, -16f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-70.45f, 28f)
                horizontalLineToRelative(41.63f)
                curveToRelative(0.79f, -2.21f, 1.49f, -4.47f, 2.09f, -6.76f)
                arcToRelative(116f, 116f, 0f, false, false, -162.54f, 0f)
                quadToRelative(0.9f, 3.44f, 2.09f, 6.76f)
                horizontalLineTo(90.45f)
                arcToRelative(20.07f, 20.07f, 0f, false, true, 18.73f, 13f)
                lineToRelative(16.06f, 42.93f)
                curveToRelative(0.92f, 0f, 1.83f, 0.07f, 2.76f, 0.07f)
                reflectiveCurveToRelative(1.82f, 0f, 2.72f, -0.07f)
                lineToRelative(16.1f, -43f)
                arcTo(20.09f, 20.09f, 0f, false, true, 165.55f, 156f)
                close()
                moveTo(44.41f, 119.73f)
                arcToRelative(139.85f, 139.85f, 0f, false, true, 167.18f, 0f)
                arcToRelative(84f, 84f, 0f, false, false, -167.18f, 0f)
                close()
                moveToRelative(53.08f, 86.51f)
                lineTo(87.68f, 180f)
                horizontalLineTo(62.1f)
                arcTo(84.46f, 84.46f, 0f, false, false, 97.49f, 206.24f)
                close()
                moveTo(193.9f, 180f)
                horizontalLineTo(168.32f)
                lineToRelative(-9.84f, 26.25f)
                arcTo(84.35f, 84.35f, 0f, false, false, 193.9f, 180f)
                close()
            }
        }.build()
        return _SteeringWheel!!
    }

@Suppress("ObjectPropertyName")
private var _SteeringWheel: ImageVector? = null
