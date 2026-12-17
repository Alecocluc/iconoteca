package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Broom: ImageVector
    get() {
        if (_Broom != null) {
            return _Broom!!
        }
        _Broom = ImageVector.Builder(
            name = "Broom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.62f, 218.6f)
                curveTo(211.35f, 207.29f, 198f, 183f, 198f, 152f)
                verticalLineTo(134.7f)
                arcToRelative(14f, 14f, 0f, false, false, -8.82f, -13f)
                lineToRelative(-24.89f, -9.83f)
                arcToRelative(10f, 10f, 0f, false, true, -5.59f, -13f)
                lineTo(180f, 45.9f)
                arcToRelative(26f, 26f, 0f, false, false, -15f, -34.33f)
                curveToRelative(-12.95f, -4.83f, -27.88f, 1.84f, -33.31f, 15f)
                lineToRelative(-21f, 53.11f)
                arcToRelative(10f, 10f, 0f, false, true, -13f, 5.61f)
                lineTo(72.37f, 75f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -15.2f, 3.19f)
                curveTo(36.49f, 99.42f, 26f, 124.26f, 26f, 152f)
                arcToRelative(109.53f, 109.53f, 0f, false, false, 30.62f, 76.16f)
                arcTo(6f, 6f, 0f, false, false, 61f, 230f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 2.62f, -11.4f)
                close()
                moveTo(65.77f, 86.52f)
                arcToRelative(2f, 2f, 0f, false, true, 2.12f, -0.43f)
                lineToRelative(25.4f, 10.29f)
                arcToRelative(22f, 22f, 0f, false, false, 28.63f, -12.32f)
                lineToRelative(21f, -53f)
                curveToRelative(3f, -7.13f, 11f, -10.81f, 18f, -8.21f)
                arcToRelative(14f, 14f, 0f, false, true, 8f, 18.54f)
                lineToRelative(-21.36f, 53.1f)
                arcTo(22.05f, 22.05f, 0f, false, false, 159.86f, 123f)
                lineToRelative(24.88f, 9.83f)
                arcTo(2f, 2f, 0f, false, true, 186f, 134.7f)
                verticalLineTo(152f)
                curveToRelative(0f, 1.34f, 0f, 2.65f, 0.08f, 4f)
                lineTo(52.74f, 102.61f)
                arcTo(110.07f, 110.07f, 0f, false, true, 65.77f, 86.52f)
                close()
                moveTo(114.33f, 218f)
                arcToRelative(89.6f, 89.6f, 0f, false, true, -25.5f, -43.5f)
                arcToRelative(6f, 6f, 0f, true, false, -11.62f, 3f)
                arcTo(102.87f, 102.87f, 0f, false, false, 97.81f, 218f)
                horizontalLineTo(63.56f)
                arcTo(97.56f, 97.56f, 0f, false, true, 38f, 152f)
                arcToRelative(87.42f, 87.42f, 0f, false, true, 8.71f, -38.86f)
                lineTo(187.35f, 169.4f)
                curveToRelative(3.15f, 19.92f, 11.77f, 36.66f, 25f, 48.6f)
                close()
            }
        }.build()
        return _Broom!!
    }

@Suppress("ObjectPropertyName")
private var _Broom: ImageVector? = null
