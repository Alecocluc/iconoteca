package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PushPin: ImageVector
    get() {
        if (_PushPin != null) {
            return _PushPin!!
        }
        _PushPin = ImageVector.Builder(
            name = "PushPin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 84.2f)
                lineTo(171.8f, 23.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(99.45f, 79.07f)
                curveToRelative(-8.08f, -3f, -32.79f, -9.45f, -59f, 11.67f)
                arcToRelative(12f, 12f, 0f, false, false, -1f, 17.84f)
                lineToRelative(51.13f, 51.13f)
                lineTo(45.17f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(45.46f, -45.47f)
                lineToRelative(51.12f, 51.12f)
                arcTo(12f, 12f, 0f, false, false, 155.9f, 220f)
                curveToRelative(0.28f, 0f, 0.57f, 0f, 0.85f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 8.73f, -4.74f)
                curveToRelative(19.83f, -26.36f, 16.51f, -47.18f, 11.71f, -58.57f)
                lineToRelative(55.3f, -55.49f)
                arcTo(12f, 12f, 0f, false, false, 232.49f, 84.2f)
                close()
                moveToRelative(-5.66f, 11.31f)
                horizontalLineToRelative(0f)
                lineTo(169.56f, 153f)
                arcToRelative(4f, 4f, 0f, false, false, -0.75f, 4.61f)
                curveToRelative(10.43f, 20.85f, -1.62f, 42f, -9.73f, 52.83f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, 0.4f)
                lineTo(45.17f, 102.93f)
                arcToRelative(4f, 4f, 0f, false, true, 0.33f, -6f)
                curveTo(58.44f, 86.53f, 70.86f, 83.74f, 80.44f, 83.74f)
                arcTo(43.9f, 43.9f, 0f, false, true, 98.6f, 87.38f)
                arcToRelative(4f, 4f, 0f, false, false, 4.62f, -0.75f)
                lineToRelative(57.27f, -57.46f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(60.68f, 60.69f)
                arcTo(4f, 4f, 0f, false, true, 226.83f, 95.51f)
                close()
            }
        }.build()
        return _PushPin!!
    }

@Suppress("ObjectPropertyName")
private var _PushPin: ImageVector? = null
