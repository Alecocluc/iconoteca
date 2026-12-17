package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Confetti: ImageVector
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
                moveTo(114.32f, 49.8f)
                arcTo(19.79f, 19.79f, 0f, false, false, 81.72f, 57f)
                lineTo(29.22f, 201.41f)
                arcTo(19.82f, 19.82f, 0f, false, false, 47.75f, 228f)
                arcToRelative(20f, 20f, 0f, false, false, 6.84f, -1.22f)
                lineTo(199f, 174.28f)
                arcToRelative(19.79f, 19.79f, 0f, false, false, 7.24f, -32.6f)
                close()
                moveTo(104.19f, 183.21f)
                lineToRelative(-31.4f, -31.4f)
                lineTo(82.94f, 123.9f)
                lineToRelative(49.16f, 49.16f)
                close()
                moveToRelative(-52.42f, 26.4f)
                close()
                moveToRelative(12f, -32.91f)
                lineTo(79.3f, 192.26f)
                lineToRelative(-24.45f, 8.89f)
                close()
                moveTo(157f, 164f)
                lineTo(92f, 99f)
                lineToRelative(10f, -27.58f)
                lineTo(184.57f, 154f)
                close()
                moveTo(128f, 40f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(116.48f, 83.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-16f, -16f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                close()
                moveToRelative(-0.69f, -40.13f)
                lineToRelative(-24f, 8f)
                arcToRelative(12f, 12f, 0f, false, true, -7.59f, -22.77f)
                lineToRelative(24f, -8f)
                arcToRelative(12f, 12f, 0f, true, true, 7.59f, 22.77f)
                close()
                moveTo(156.6f, 65.93f)
                curveTo(159.83f, 47.47f, 173.39f, 36f, 192f, 36f)
                curveToRelative(6.45f, 0f, 8.69f, -2.49f, 10f, -4.92f)
                arcToRelative(18f, 18f, 0f, false, false, 2f, -7.22f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                curveToRelative(0f, 14.47f, -9.59f, 36f, -36f, 36f)
                curveToRelative(-4.94f, 0f, -10.21f, 1.19f, -11.76f, 10.06f)
                arcTo(12f, 12f, 0f, false, true, 168.43f, 80f)
                arcToRelative(12.35f, 12.35f, 0f, false, true, -2.08f, -0.18f)
                arcTo(12f, 12f, 0f, false, true, 156.6f, 65.93f)
                close()
            }
        }.build()
        return _Confetti!!
    }

@Suppress("ObjectPropertyName")
private var _Confetti: ImageVector? = null
