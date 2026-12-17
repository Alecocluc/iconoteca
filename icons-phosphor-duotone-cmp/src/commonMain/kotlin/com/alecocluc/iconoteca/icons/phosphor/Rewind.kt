package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Rewind: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 71.85f)
                verticalLineToRelative(112.3f)
                arcToRelative(7.91f, 7.91f, 0f, false, true, -12.18f, 6.59f)
                lineToRelative(-88.19f, -56.15f)
                arcToRelative(7.8f, 7.8f, 0f, false, true, 0f, -13.18f)
                lineToRelative(88.19f, -56.15f)
                arcTo(7.91f, 7.91f, 0f, false, true, 224f, 71.85f)
                close()
                moveTo(107.82f, 65.26f)
                lineTo(19.63f, 121.41f)
                arcToRelative(7.8f, 7.8f, 0f, false, false, 0f, 13.18f)
                lineToRelative(88.19f, 56.15f)
                arcTo(7.91f, 7.91f, 0f, false, false, 120f, 184.15f)
                verticalLineTo(71.85f)
                arcTo(7.91f, 7.91f, 0f, false, false, 107.82f, 65.26f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.77f, 58f)
                arcToRelative(16f, 16f, 0f, false, false, -16.25f, 0.53f)
                lineTo(128f, 109.14f)
                verticalLineTo(71.84f)
                arcTo(15.91f, 15.91f, 0f, false, false, 103.52f, 58.5f)
                lineTo(15.33f, 114.66f)
                arcToRelative(15.8f, 15.8f, 0f, false, false, 0f, 26.68f)
                lineToRelative(88.19f, 56.16f)
                arcTo(15.91f, 15.91f, 0f, false, false, 128f, 184.16f)
                verticalLineToRelative(-37.3f)
                lineToRelative(79.52f, 50.64f)
                arcTo(15.91f, 15.91f, 0f, false, false, 232f, 184.16f)
                verticalLineTo(71.84f)
                arcTo(15.83f, 15.83f, 0f, false, false, 223.77f, 58f)
                close()
                moveTo(112f, 183.93f)
                lineTo(24.18f, 128f)
                lineTo(112f, 72.06f)
                close()
                moveToRelative(104f, 0f)
                lineTo(128.18f, 128f)
                lineTo(216f, 72.06f)
                close()
            }
        }.build()
        return _Rewind!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind: ImageVector? = null
