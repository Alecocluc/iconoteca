package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Rocket: ImageVector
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
            ) {
                moveTo(152f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 152f, 224f)
                close()
                moveToRelative(71.62f, -68.17f)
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
                moveToRelative(-139.23f, 34f)
                quadTo(68.28f, 160.5f, 64.83f, 132.16f)
                lineTo(48f, 152.36f)
                lineTo(60.36f, 208f)
                lineToRelative(0.18f, -0.13f)
                close()
                moveTo(140f, 100f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 140f, 100f)
                close()
                moveToRelative(68f, 52.36f)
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
