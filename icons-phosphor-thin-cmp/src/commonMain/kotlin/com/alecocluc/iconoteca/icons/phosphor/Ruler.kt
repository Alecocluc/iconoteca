package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Ruler: ImageVector
    get() {
        if (_Ruler != null) {
            return _Ruler!!
        }
        _Ruler = ImageVector.Builder(
            name = "Ruler",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 76.2f)
                lineTo(179.8f, 23.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(23.51f, 162.83f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineTo(76.2f, 232.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineTo(232.49f, 93.17f)
                arcTo(12f, 12f, 0f, false, false, 232.49f, 76.2f)
                close()
                moveToRelative(-5.66f, 11.31f)
                lineTo(87.51f, 226.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.65f, 0f)
                lineTo(29.17f, 174.14f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.65f)
                lineTo(64f, 133.66f)
                lineToRelative(29.17f, 29.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(69.65f, 128f)
                lineTo(96f, 101.66f)
                lineToRelative(29.17f, 29.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(101.65f, 96f)
                lineTo(128f, 69.66f)
                lineToRelative(29.17f, 29.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(133.66f, 64f)
                lineToRelative(34.83f, -34.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.65f, 0f)
                lineToRelative(52.69f, 52.69f)
                arcTo(4f, 4f, 0f, false, true, 226.83f, 87.51f)
                close()
            }
        }.build()
        return _Ruler!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler: ImageVector? = null
