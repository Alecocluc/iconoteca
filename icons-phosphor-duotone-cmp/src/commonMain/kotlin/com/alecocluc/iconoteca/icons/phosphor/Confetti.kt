package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Confetti: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(58.89f, 154.89f)
                lineToRelative(42.22f, 42.22f)
                lineToRelative(-50.63f, 18.4f)
                arcToRelative(7.79f, 7.79f, 0f, false, true, -10f, -10f)
                close()
                moveToRelative(138.82f, -4.72f)
                lineTo(105.83f, 58.29f)
                arcTo(7.79f, 7.79f, 0f, false, false, 93f, 61.14f)
                lineToRelative(-14.9f, 41f)
                lineToRelative(75.82f, 75.82f)
                lineToRelative(41f, -14.9f)
                arcTo(7.79f, 7.79f, 0f, false, false, 197.71f, 150.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(111.49f, 52.63f)
                arcToRelative(15.8f, 15.8f, 0f, false, false, -26f, 5.77f)
                lineTo(33f, 202.78f)
                arcTo(15.83f, 15.83f, 0f, false, false, 47.76f, 224f)
                arcToRelative(16f, 16f, 0f, false, false, 5.46f, -1f)
                lineToRelative(144.37f, -52.5f)
                arcToRelative(15.8f, 15.8f, 0f, false, false, 5.78f, -26f)
                close()
                moveToRelative(-8.33f, 135.21f)
                lineToRelative(-35f, -35f)
                lineToRelative(13.16f, -36.21f)
                lineToRelative(58.05f, 58.05f)
                close()
                moveToRelative(-55f, 20f)
                lineToRelative(14f, -38.41f)
                lineToRelative(24.45f, 24.45f)
                close()
                moveTo(156f, 168.64f)
                lineTo(87.36f, 100f)
                lineToRelative(13f, -35.87f)
                lineToRelative(91.43f, 91.43f)
                close()
                moveTo(160f, 72f)
                arcToRelative(37.8f, 37.8f, 0f, false, true, 3.84f, -15.58f)
                curveTo(169.14f, 45.83f, 179.14f, 40f, 192f, 40f)
                curveToRelative(6.7f, 0f, 11f, -2.29f, 13.65f, -7.21f)
                arcTo(22f, 22f, 0f, false, false, 208f, 23.94f)
                arcTo(8f, 8f, 0f, false, true, 224f, 24f)
                curveToRelative(0f, 12.86f, -8.52f, 32f, -32f, 32f)
                curveToRelative(-6.7f, 0f, -11f, 2.29f, -13.65f, 7.21f)
                arcTo(22f, 22f, 0f, false, false, 176f, 72.06f)
                arcTo(8f, 8f, 0f, false, true, 160f, 72f)
                close()
                moveTo(136f, 40f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(101.66f, 82.34f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, 11.31f)
                lineToRelative(-16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                close()
                moveToRelative(4.87f, -42.75f)
                lineToRelative(-24f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -5.06f, -15.18f)
                lineToRelative(24f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 5.06f, 15.18f)
                close()
            }
        }.build()
        return _Confetti!!
    }

@Suppress("ObjectPropertyName")
private var _Confetti: ImageVector? = null
