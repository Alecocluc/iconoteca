package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WaveTriangle: ImageVector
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
                moveTo(236.86f, 131.51f)
                lineToRelative(-52f, 72f)
                arcToRelative(6f, 6f, 0f, false, true, -9.72f, 0f)
                lineTo(76f, 66.25f)
                lineTo(28.86f, 131.51f)
                arcToRelative(6f, 6f, 0f, true, true, -9.72f, -7f)
                lineToRelative(52f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 9.72f, 0f)
                lineTo(180f, 189.75f)
                lineToRelative(47.14f, -65.26f)
                arcToRelative(6f, 6f, 0f, false, true, 9.72f, 7f)
                close()
            }
        }.build()
        return _WaveTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _WaveTriangle: ImageVector? = null
