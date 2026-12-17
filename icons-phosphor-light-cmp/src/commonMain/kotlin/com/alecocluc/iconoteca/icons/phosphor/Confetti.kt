package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Confetti: ImageVector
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
                moveTo(110.08f, 54f)
                arcToRelative(13.8f, 13.8f, 0f, false, false, -22.73f, 5.05f)
                lineTo(34.85f, 203.47f)
                arcTo(13.82f, 13.82f, 0f, false, false, 47.76f, 222f)
                arcToRelative(14f, 14f, 0f, false, false, 4.77f, -0.85f)
                lineToRelative(144.38f, -52.5f)
                arcToRelative(13.8f, 13.8f, 0f, false, false, 5f, -22.73f)
                close()
                moveTo(48.43f, 209.87f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, -2.3f, -2.3f)
                lineTo(61.31f, 165.8f)
                lineTo(90.2f, 194.68f)
                close()
                moveToRelative(54.21f, -19.71f)
                lineToRelative(-36.8f, -36.81f)
                lineTo(80.51f, 113f)
                lineTo(143f, 175.49f)
                close()
                moveTo(194f, 156.07f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, -1.14f, 1.3f)
                lineTo(155.44f, 171f)
                lineTo(85f, 100.55f)
                lineTo(98.63f, 63.19f)
                arcToRelative(1.72f, 1.72f, 0f, false, true, 1.3f, -1.14f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, 0.41f, 0f)
                arcToRelative(1.72f, 1.72f, 0f, false, true, 1.25f, 0.53f)
                lineToRelative(91.88f, 91.88f)
                arcTo(1.73f, 1.73f, 0f, false, true, 194f, 156.07f)
                close()
                moveTo(162f, 72f)
                arcToRelative(35.52f, 35.52f, 0f, false, true, 3.63f, -14.68f)
                curveTo(170.57f, 47.44f, 179.93f, 42f, 192f, 42f)
                curveToRelative(7.47f, 0f, 12.53f, -2.74f, 15.48f, -8.38f)
                arcTo(24.18f, 24.18f, 0f, false, false, 210f, 24f)
                arcTo(6f, 6f, 0f, false, true, 216f, 18f)
                horizontalLineToRelative(0f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                curveToRelative(0f, 10.38f, -6.27f, 30f, -30f, 30f)
                curveToRelative(-7.47f, 0f, -12.53f, 2.74f, -15.48f, 8.38f)
                arcTo(24f, 24f, 0f, false, false, 174f, 72f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(0f)
                arcTo(6f, 6f, 0f, false, true, 162f, 72f)
                close()
                moveTo(138f, 40f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(98.24f, 83.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-16f, -16f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
                moveToRelative(5.66f, -46.07f)
                lineToRelative(-24f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, -3.8f, -11.38f)
                lineToRelative(24f, -8f)
                arcToRelative(6f, 6f, 0f, false, true, 3.8f, 11.38f)
                close()
            }
        }.build()
        return _Confetti!!
    }

@Suppress("ObjectPropertyName")
private var _Confetti: ImageVector? = null
