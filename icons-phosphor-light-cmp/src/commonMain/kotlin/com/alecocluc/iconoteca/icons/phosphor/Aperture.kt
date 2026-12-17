package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Aperture: ImageVector
    get() {
        if (_Aperture != null) {
            return _Aperture!!
        }
        _Aperture = ImageVector.Builder(
            name = "Aperture",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.12f, 55.88f)
                arcTo(102f, 102f, 0f, false, false, 55.87f, 200.12f)
                arcTo(102f, 102f, 0f, true, false, 200.12f, 55.88f)
                close()
                moveToRelative(-102f, 66.67f)
                lineToRelative(19.65f, -23.14f)
                lineToRelative(29.86f, 5.46f)
                lineToRelative(10.21f, 28.58f)
                lineToRelative(-19.65f, 23.14f)
                lineToRelative(-29.86f, -5.46f)
                close()
                moveTo(209.93f, 90.69f)
                arcToRelative(90.24f, 90.24f, 0f, false, true, -2f, 78.63f)
                lineToRelative(-56.14f, -10.24f)
                close()
                moveToRelative(-6.16f, -11.28f)
                lineToRelative(-36.94f, 43.48f)
                lineTo(136.66f, 38.42f)
                arcToRelative(89.31f, 89.31f, 0f, false, true, 55f, 25.94f)
                arcTo(91.33f, 91.33f, 0f, false, true, 203.77f, 79.41f)
                close()
                moveToRelative(-139.41f, -15f)
                arcTo(89.37f, 89.37f, 0f, false, true, 123.81f, 38.1f)
                lineTo(143f, 91.82f)
                lineTo(54.75f, 75.71f)
                arcTo(91.2f, 91.2f, 0f, false, true, 64.36f, 64.36f)
                close()
                moveTo(48f, 86.68f)
                lineToRelative(56.14f, 10.24f)
                lineTo(46.07f, 165.31f)
                arcToRelative(90.24f, 90.24f, 0f, false, true, 2f, -78.63f)
                close()
                moveToRelative(4.21f, 89.91f)
                lineToRelative(36.94f, -43.48f)
                lineToRelative(30.17f, 84.47f)
                arcToRelative(89.31f, 89.31f, 0f, false, true, -55f, -25.94f)
                arcTo(91.33f, 91.33f, 0f, false, true, 52.23f, 176.59f)
                close()
                moveToRelative(139.41f, 15f)
                arcToRelative(89.32f, 89.32f, 0f, false, true, -59.45f, 26.26f)
                lineTo(113f, 164.18f)
                lineToRelative(88.24f, 16.11f)
                arcTo(91.2f, 91.2f, 0f, false, true, 191.64f, 191.64f)
                close()
            }
        }.build()
        return _Aperture!!
    }

@Suppress("ObjectPropertyName")
private var _Aperture: ImageVector? = null
