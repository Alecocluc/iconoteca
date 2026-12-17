package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Butterfly: ImageVector
    get() {
        if (_Butterfly != null) {
            return _Butterfly!!
        }
        _Butterfly = ImageVector.Builder(
            name = "Butterfly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.5f, 52.94f)
                curveTo(224.89f, 47f, 218f, 44f, 208.93f, 44f)
                curveToRelative(-25.86f, 0f, -61.28f, 28.73f, -76.93f, 57.28f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(45.28f)
                curveTo(108.35f, 72.73f, 72.93f, 44f, 47.07f, 44f)
                curveToRelative(-9f, 0f, -16f, 3f, -20.57f, 8.94f)
                curveToRelative(-11.1f, 14.26f, -6f, 42.25f, 0.5f, 67.75f)
                curveToRelative(3.67f, 14.42f, 10.55f, 24.64f, 20.48f, 30.38f)
                arcToRelative(36.79f, 36.79f, 0f, false, false, 12.75f, 4.45f)
                arcTo(40f, 40f, 0f, true, false, 128f, 197.43f)
                arcToRelative(40f, 40f, 0f, true, false, 67.77f, -41.9f)
                arcToRelative(36.82f, 36.82f, 0f, false, false, 12.75f, -4.46f)
                curveToRelative(9.93f, -5.74f, 16.81f, -16f, 20.48f, -30.38f)
                curveTo(235.47f, 95.19f, 240.6f, 67.2f, 229.5f, 52.94f)
                close()
                moveTo(92f, 212f)
                arcToRelative(32.12f, 32.12f, 0f, false, true, -3.56f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, -0.88f, -8f)
                arcTo(39.64f, 39.64f, 0f, false, false, 67.78f, 148f)
                curveToRelative(-22.8f, 1.24f, -30.68f, -20f, -33f, -29.24f)
                curveToRelative(-5.65f, -22.24f, -11f, -49.26f, -1.95f, -60.87f)
                curveTo(35.87f, 53.91f, 40.54f, 52f, 47.07f, 52f)
                curveTo(76.55f, 52f, 124f, 98.68f, 124f, 127.67f)
                verticalLineTo(180f)
                arcTo(32f, 32f, 0f, false, true, 92f, 212f)
                close()
                moveToRelative(129.24f, -93.28f)
                curveToRelative(-2.34f, 9.22f, -10.22f, 30.47f, -33f, 29.24f)
                arcTo(39.68f, 39.68f, 0f, false, false, 168.44f, 140f)
                arcToRelative(4f, 4f, 0f, false, false, -0.88f, 8f)
                arcTo(32.1f, 32.1f, 0f, true, true, 132f, 180f)
                verticalLineTo(127.67f)
                curveToRelative(0f, -29f, 47.45f, -75.67f, 76.93f, -75.67f)
                curveToRelative(6.53f, 0f, 11.2f, 1.91f, 14.26f, 5.85f)
                curveTo(232.22f, 69.46f, 226.89f, 96.48f, 221.24f, 118.72f)
                close()
            }
        }.build()
        return _Butterfly!!
    }

@Suppress("ObjectPropertyName")
private var _Butterfly: ImageVector? = null
