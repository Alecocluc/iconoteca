package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WaveTriangle: ImageVector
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
            ) {
                moveTo(235.24f, 130.34f)
                lineToRelative(-52f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -6.48f, 0f)
                lineTo(76f, 62.83f)
                lineTo(27.24f, 130.34f)
                arcToRelative(4f, 4f, 0f, true, true, -6.48f, -4.68f)
                lineToRelative(52f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 6.48f, 0f)
                lineTo(180f, 193.17f)
                lineToRelative(48.76f, -67.51f)
                arcToRelative(4f, 4f, 0f, false, true, 6.48f, 4.68f)
                close()
            }
        }.build()
        return _WaveTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _WaveTriangle: ImageVector? = null
