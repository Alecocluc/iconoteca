package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(94.81f, 192f)
                lineTo(65.36f, 214.24f)
                arcToRelative(8f, 8f, 0f, false, true, -12.81f, -4.51f)
                lineTo(40.19f, 154.1f)
                arcToRelative(8f, 8f, 0f, false, true, 1.66f, -6.86f)
                lineToRelative(30.31f, -36.33f)
                curveTo(71f, 134.25f, 76.7f, 161.43f, 94.81f, 192f)
                close()
                moveToRelative(119.34f, -44.76f)
                lineToRelative(-30.31f, -36.33f)
                curveToRelative(1.21f, 23.34f, -4.54f, 50.52f, -22.65f, 81.09f)
                lineToRelative(29.45f, 22.24f)
                arcToRelative(8f, 8f, 0f, false, false, 12.81f, -4.51f)
                lineToRelative(12.36f, -55.63f)
                arcTo(8f, 8f, 0f, false, false, 214.15f, 147.24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 152f, 224f)
                close()
                moveTo(128f, 112f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 112f)
                close()
                moveToRelative(95.62f, 43.83f)
                lineToRelative(-12.36f, 55.63f)
                arcToRelative(16f, 16f, 0f, false, true, -25.51f, 9.11f)
                lineTo(158.51f, 200f)
                horizontalLineToRelative(-61f)
                lineTo(70.25f, 220.57f)
                arcToRelative(16f, 16f, 0f, false, true, -25.51f, -9.11f)
                lineTo(32.38f, 155.83f)
                arcToRelative(16.09f, 16.09f, 0f, false, true, 3.32f, -13.71f)
                lineToRelative(28.56f, -34.26f)
                arcToRelative(123.07f, 123.07f, 0f, false, true, 8.57f, -36.67f)
                curveToRelative(12.9f, -32.34f, 36f, -52.63f, 45.37f, -59.85f)
                arcToRelative(16f, 16f, 0f, false, true, 19.6f, 0f)
                curveToRelative(9.34f, 7.22f, 32.47f, 27.51f, 45.37f, 59.85f)
                arcToRelative(123.07f, 123.07f, 0f, false, true, 8.57f, 36.67f)
                lineToRelative(28.56f, 34.26f)
                arcTo(16.09f, 16.09f, 0f, false, true, 223.62f, 155.83f)
                close()
                moveTo(99.43f, 184f)
                horizontalLineToRelative(57.14f)
                curveToRelative(21.12f, -37.54f, 25.07f, -73.48f, 11.74f, -106.88f)
                curveTo(156.55f, 47.64f, 134.49f, 29f, 128f, 24f)
                curveToRelative(-6.51f, 5f, -28.57f, 23.64f, -40.33f, 53.12f)
                curveTo(74.36f, 110.52f, 78.31f, 146.46f, 99.43f, 184f)
                close()
                moveToRelative(-15f, 5.85f)
                quadTo(68.28f, 160.5f, 64.83f, 132.16f)
                lineTo(48f, 152.36f)
                lineTo(60.36f, 208f)
                lineToRelative(0.18f, -0.13f)
                close()
                moveTo(208f, 152.36f)
                lineToRelative(-16.83f, -20.2f)
                quadToRelative(-3.42f, 28.28f, -19.56f, 57.69f)
                lineToRelative(23.85f, 18f)
                lineToRelative(0.18f, 0.13f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
