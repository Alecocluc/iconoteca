package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Play: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(228.23f, 134.69f)
                lineTo(84.15f, 222.81f)
                arcTo(8f, 8f, 0f, false, true, 72f, 216.12f)
                verticalLineTo(39.88f)
                arcToRelative(8f, 8f, 0f, false, true, 12.15f, -6.69f)
                lineToRelative(144.08f, 88.12f)
                arcTo(7.82f, 7.82f, 0f, false, true, 228.23f, 134.69f)
                close()
            }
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
