package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Play: ImageVector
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
                moveTo(232.4f, 114.49f)
                lineTo(88.32f, 26.35f)
                arcToRelative(16f, 16f, 0f, false, false, -16.2f, -0.3f)
                arcTo(15.86f, 15.86f, 0f, false, false, 64f, 39.87f)
                verticalLineTo(216.13f)
                arcTo(15.94f, 15.94f, 0f, false, false, 80f, 232f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, 8.36f, -2.35f)
                lineTo(232.4f, 141.51f)
                arcToRelative(15.81f, 15.81f, 0f, false, false, 0f, -27f)
                close()
                moveTo(80f, 215.94f)
                verticalLineTo(40f)
                lineToRelative(143.83f, 88f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
