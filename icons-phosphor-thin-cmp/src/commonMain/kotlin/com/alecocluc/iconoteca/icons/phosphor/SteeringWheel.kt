package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SteeringWheel: ImageVector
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
                moveTo(128f, 148f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 148f)
                close()
                moveToRelative(100f, -20f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveTo(36f, 128f)
                quadToRelative(0f, 4.53f, 0.44f, 8.94f)
                arcToRelative(131.94f, 131.94f, 0f, false, true, 183.12f, 0f)
                quadToRelative(0.44f, -4.41f, 0.44f, -8.94f)
                arcToRelative(92f, 92f, 0f, false, false, -184f, 0f)
                close()
                moveToRelative(77.75f, 90.9f)
                lineTo(94.2f, 166.6f)
                arcToRelative(4f, 4f, 0f, false, false, -3.75f, -2.6f)
                horizontalLineTo(43.34f)
                arcTo(92.31f, 92.31f, 0f, false, false, 113.75f, 218.9f)
                close()
                moveTo(128f, 220f)
                curveToRelative(1.78f, 0f, 3.55f, -0.06f, 5.3f, -0.16f)
                lineToRelative(21f, -56.05f)
                arcTo(12f, 12f, 0f, false, true, 165.55f, 156f)
                horizontalLineToRelative(50.09f)
                arcToRelative(91.61f, 91.61f, 0f, false, false, 2.43f, -9.21f)
                arcToRelative(124f, 124f, 0f, false, false, -180.14f, 0f)
                arcTo(91.61f, 91.61f, 0f, false, false, 40.36f, 156f)
                horizontalLineTo(90.45f)
                arcToRelative(12f, 12f, 0f, false, true, 11.24f, 7.8f)
                lineToRelative(21f, 56f)
                curveTo(124.42f, 219.94f, 126.2f, 220f, 128f, 220f)
                close()
                moveToRelative(84.66f, -56f)
                horizontalLineTo(165.55f)
                arcToRelative(4f, 4f, 0f, false, false, -3.75f, 2.6f)
                lineToRelative(-19.6f, 52.3f)
                arcTo(92.26f, 92.26f, 0f, false, false, 212.66f, 164f)
                close()
            }
        }.build()
        return _SteeringWheel!!
    }

@Suppress("ObjectPropertyName")
private var _SteeringWheel: ImageVector? = null
