package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Play: ImageVector
    get() {
        if (_Play != null) {
            return _Play!!
        }
        _Play = ImageVector.Builder(
            name = "Play",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.49f, 111.07f)
                lineTo(90.41f, 22.94f)
                arcTo(20f, 20f, 0f, false, false, 60f, 39.87f)
                verticalLineTo(216.13f)
                arcToRelative(20f, 20f, 0f, false, false, 30.41f, 16.93f)
                lineToRelative(144.08f, -88.13f)
                arcToRelative(19.82f, 19.82f, 0f, false, false, 0f, -33.86f)
                close()
                moveTo(84f, 208.85f)
                verticalLineTo(47.15f)
                lineTo(216.16f, 128f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
