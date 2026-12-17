package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HeartHalf: ImageVector
    get() {
        if (_HeartHalf != null) {
            return _HeartHalf!!
        }
        _HeartHalf = ImageVector.Builder(
            name = "HeartHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.74f, 44.86f)
                arcTo(4f, 4f, 0f, false, false, 167.26f, 37f)
                curveTo(150.09f, 40.21f, 136.19f, 49.57f, 128f, 63.12f)
                curveTo(118f, 46.21f, 99.46f, 36f, 78f, 36f)
                arcTo(58.07f, 58.07f, 0f, false, false, 20f, 94f)
                curveToRelative(0f, 28.59f, 18f, 58.47f, 53.4f, 88.79f)
                arcToRelative(333.81f, 333.81f, 0f, false, false, 52.7f, 36.73f)
                arcToRelative(4f, 4f, 0f, false, false, 1.9f, 0.48f)
                arcToRelative(4f, 4f, 0f, false, false, 1.89f, -0.49f)
                horizontalLineToRelative(0f)
                arcToRelative(328.8f, 328.8f, 0f, false, false, 40.54f, -26.87f)
                arcToRelative(4f, 4f, 0f, true, false, -4.88f, -6.33f)
                arcTo(343.7f, 343.7f, 0f, false, true, 132f, 209.09f)
                verticalLineTo(72.85f)
                curveTo(138.24f, 58.26f, 151.58f, 48.07f, 168.74f, 44.86f)
                close()
                moveTo(124f, 209.08f)
                curveToRelative(-21.73f, -13f, -96f, -61.16f, -96f, -115.08f)
                arcTo(50.06f, 50.06f, 0f, false, true, 78f, 44f)
                curveToRelative(20.83f, 0f, 38.39f, 11f, 46f, 28.8f)
                close()
                moveTo(232.11f, 92f)
                lineToRelative(-0.44f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -3.56f)
                arcToRelative(49.88f, 49.88f, 0f, false, false, -21.92f, -36f)
                arcToRelative(4f, 4f, 0f, false, true, 4.44f, -6.65f)
                arcToRelative(57.88f, 57.88f, 0f, false, true, 25.43f, 41.79f)
                arcTo(4f, 4f, 0f, false, true, 232.11f, 92f)
                close()
                moveToRelative(-5.23f, 37.81f)
                curveToRelative(-5.5f, 11f, -13.55f, 22.32f, -23.94f, 33.56f)
                arcToRelative(4f, 4f, 0f, false, true, -5.88f, -5.43f)
                curveToRelative(9.88f, -10.68f, 17.5f, -21.35f, 22.66f, -31.71f)
                arcToRelative(4f, 4f, 0f, true, true, 7.16f, 3.58f)
                close()
            }
        }.build()
        return _HeartHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HeartHalf: ImageVector? = null
