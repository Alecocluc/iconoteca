package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WaveTriangle: ImageVector
    get() {
        if (_WaveTriangle != null) {
            return _WaveTriangle!!
        }
        _WaveTriangle = ImageVector.Builder(
            name = "WaveTriangle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(76f, 56f)
                lineToRelative(52f, 72f)
                horizontalLineTo(24f)
                close()
                moveToRelative(156f, 72f)
                horizontalLineTo(128f)
                lineToRelative(52f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.48f, 132.68f)
                lineToRelative(-52f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, -13f, 0f)
                lineTo(76f, 69.66f)
                lineToRelative(-45.51f, 63f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.36f)
                lineToRelative(52f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, 0f)
                lineToRelative(97.51f, 135f)
                lineToRelative(45.51f, -63f)
                arcToRelative(8f, 8f, 0f, true, true, 13f, 9.36f)
                close()
            }
        }.build()
        return _WaveTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _WaveTriangle: ImageVector? = null
