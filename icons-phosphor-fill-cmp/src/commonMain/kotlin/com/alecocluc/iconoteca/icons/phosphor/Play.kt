package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Play: ImageVector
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
                moveTo(240f, 128f)
                arcToRelative(15.74f, 15.74f, 0f, false, true, -7.6f, 13.51f)
                lineTo(88.32f, 229.65f)
                arcToRelative(16f, 16f, 0f, false, true, -16.2f, 0.3f)
                arcTo(15.86f, 15.86f, 0f, false, true, 64f, 216.13f)
                verticalLineTo(39.87f)
                arcToRelative(15.86f, 15.86f, 0f, false, true, 8.12f, -13.82f)
                arcToRelative(16f, 16f, 0f, false, true, 16.2f, 0.3f)
                lineTo(232.4f, 114.49f)
                arcTo(15.74f, 15.74f, 0f, false, true, 240f, 128f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
