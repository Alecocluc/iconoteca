package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WaveTriangle: ImageVector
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
                moveTo(241.73f, 135f)
                lineToRelative(-52f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -19.46f, 0f)
                lineTo(76f, 76.5f)
                lineTo(33.73f, 135f)
                arcTo(12f, 12f, 0f, true, true, 14.27f, 121f)
                lineToRelative(52f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 19.46f, 0f)
                lineTo(180f, 179.5f)
                lineTo(222.27f, 121f)
                arcTo(12f, 12f, 0f, true, true, 241.73f, 135f)
                close()
            }
        }.build()
        return _WaveTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _WaveTriangle: ImageVector? = null
