package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pentagram: ImageVector
    get() {
        if (_Pentagram != null) {
            return _Pentagram!!
        }
        _Pentagram = ImageVector.Builder(
            name = "Pentagram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.29f, 91.67f)
                arcTo(13.8f, 13.8f, 0f, false, false, 224f, 82f)
                horizontalLineTo(161.48f)
                lineTo(141.33f, 19.87f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, -26.64f, -0.05f)
                lineTo(94.51f, 82f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, false, -8.21f, 25.35f)
                lineToRelative(50.65f, 36.44f)
                lineTo(55.05f, 203.63f)
                arcToRelative(13.78f, 13.78f, 0f, false, false, 5.09f, 15.64f)
                arcToRelative(13.77f, 13.77f, 0f, false, false, 16.43f, 0f)
                lineToRelative(51.43f, -37f)
                lineToRelative(51.41f, 37f)
                arcTo(14f, 14f, 0f, false, false, 201f, 203.63f)
                lineToRelative(-19.42f, -59.85f)
                lineToRelative(50.67f, -36.46f)
                arcTo(13.79f, 13.79f, 0f, false, false, 237.29f, 91.67f)
                close()
                moveTo(126.11f, 23.49f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, 3.79f, 0f)
                lineToRelative(19f, 58.46f)
                horizontalLineTo(107.13f)
                close()
                moveTo(30.85f, 97.61f)
                arcToRelative(1.86f, 1.86f, 0f, false, true, -0.73f, -2.23f)
                arcTo(1.88f, 1.88f, 0f, false, true, 32f, 94f)
                horizontalLineTo(90.62f)
                lineToRelative(-12.26f, 37.8f)
                close()
                moveToRelative(38.69f, 112f)
                arcToRelative(2f, 2f, 0f, false, true, -3.08f, -2.24f)
                horizontalLineToRelative(0f)
                lineToRelative(18.23f, -56.2f)
                lineToRelative(33f, 23.77f)
                close()
                moveToRelative(19f, -70.42f)
                lineTo(103.24f, 94f)
                horizontalLineToRelative(49.52f)
                lineToRelative(14.65f, 45.16f)
                lineTo(128f, 167.51f)
                close()
                moveToRelative(100.95f, 68.18f)
                arcToRelative(2f, 2f, 0f, false, true, -3.1f, 2.22f)
                lineTo(138.27f, 174.9f)
                lineToRelative(33f, -23.77f)
                close()
                moveTo(225.17f, 97.59f)
                lineToRelative(-47.53f, 34.2f)
                lineTo(165.38f, 94f)
                horizontalLineTo(224f)
                arcToRelative(1.86f, 1.86f, 0f, false, true, 1.9f, 1.39f)
                arcTo(1.83f, 1.83f, 0f, false, true, 225.17f, 97.59f)
                close()
            }
        }.build()
        return _Pentagram!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagram: ImageVector? = null
