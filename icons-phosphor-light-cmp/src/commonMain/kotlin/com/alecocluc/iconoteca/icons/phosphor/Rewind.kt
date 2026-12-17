package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Rewind: ImageVector
    get() {
        if (_Rewind != null) {
            return _Rewind!!
        }
        _Rewind = ImageVector.Builder(
            name = "Rewind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.81f, 59.72f)
                arcToRelative(14f, 14f, 0f, false, false, -14.22f, 0.46f)
                lineTo(126f, 112.79f)
                verticalLineTo(71.84f)
                arcToRelative(13.83f, 13.83f, 0f, false, false, -7.19f, -12.12f)
                arcToRelative(14f, 14f, 0f, false, false, -14.22f, 0.46f)
                lineTo(16.41f, 116.35f)
                arcToRelative(13.79f, 13.79f, 0f, false, false, 0f, 23.3f)
                lineToRelative(88.18f, 56.17f)
                arcToRelative(14f, 14f, 0f, false, false, 14.22f, 0.46f)
                arcTo(13.83f, 13.83f, 0f, false, false, 126f, 184.16f)
                verticalLineTo(143.21f)
                lineToRelative(82.59f, 52.61f)
                arcToRelative(14f, 14f, 0f, false, false, 14.22f, 0.46f)
                arcTo(13.83f, 13.83f, 0f, false, false, 230f, 184.16f)
                verticalLineTo(71.84f)
                arcTo(13.83f, 13.83f, 0f, false, false, 222.81f, 59.72f)
                close()
                moveTo(114f, 184.16f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -1f, 1.59f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -2f, -0.06f)
                lineTo(22.85f, 129.53f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 0f, -3.06f)
                lineTo(111f, 70.31f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 1f, -0.32f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 0.26f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 1f, 1.59f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -1f, 1.59f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -2f, -0.06f)
                lineToRelative(-88.19f, -56.16f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 0f, -3.06f)
                lineTo(215f, 70.31f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 1f, -0.32f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 0.26f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 1f, 1.59f)
                close()
            }
        }.build()
        return _Rewind!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind: ImageVector? = null
