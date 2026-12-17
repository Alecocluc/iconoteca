package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Confetti: ImageVector
    get() {
        if (_Confetti != null) {
            return _Confetti!!
        }
        _Confetti = ImageVector.Builder(
            name = "Confetti",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108.66f, 55.46f)
                arcToRelative(11.79f, 11.79f, 0f, false, false, -19.43f, 4.31f)
                lineTo(36.73f, 204.15f)
                arcToRelative(11.81f, 11.81f, 0f, false, false, 11f, 15.85f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, 4.08f, -0.73f)
                lineToRelative(144.38f, -52.5f)
                arcToRelative(11.79f, 11.79f, 0f, false, false, 4.31f, -19.43f)
                close()
                moveToRelative(-6.53f, 137f)
                lineTo(63.52f, 153.87f)
                lineToRelative(16.19f, -44.51f)
                lineToRelative(66.92f, 66.93f)
                close()
                moveToRelative(-53f, 19.28f)
                arcToRelative(3.81f, 3.81f, 0f, false, true, -4.87f, -4.87f)
                lineToRelative(16.27f, -44.72f)
                lineToRelative(33.32f, 33.32f)
                close()
                moveToRelative(146.8f, -55.25f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -2.42f, 2.74f)
                lineToRelative(-38.56f, 14f)
                lineTo(82.72f, 101.07f)
                lineToRelative(14f, -38.56f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, 2.74f, -2.42f)
                arcToRelative(4.32f, 4.32f, 0f, false, true, 0.85f, -0.09f)
                arcTo(3.65f, 3.65f, 0f, false, true, 103f, 61.12f)
                lineTo(194.88f, 153f)
                arcTo(3.78f, 3.78f, 0f, false, true, 195.91f, 156.51f)
                close()
                moveTo(220f, 24f)
                curveToRelative(0f, 9.68f, -5.85f, 28f, -28f, 28f)
                curveToRelative(-8.31f, 0f, -14.18f, 3.29f, -17.42f, 9.79f)
                arcTo(26.12f, 26.12f, 0f, false, false, 172f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(34.06f, 34.06f, 0f, false, true, 3.42f, -13.79f)
                curveTo(170.66f, 51.73f, 177.56f, 44f, 192f, 44f)
                curveToRelative(19.29f, 0f, 20f, -18f, 20f, -20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(0f)
                arcTo(4f, 4f, 0f, false, true, 220f, 24f)
                close()
                moveTo(140f, 40f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(94.83f, 85.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-16f, -16f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
                moveToRelative(6.43f, -49.37f)
                lineToRelative(-24f, 8f)
                arcTo(4f, 4f, 0f, false, true, 216f, 84f)
                arcToRelative(4f, 4f, 0f, false, true, -1.27f, -7.79f)
                lineToRelative(24f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.53f, 7.59f)
                close()
            }
        }.build()
        return _Confetti!!
    }

@Suppress("ObjectPropertyName")
private var _Confetti: ImageVector? = null
