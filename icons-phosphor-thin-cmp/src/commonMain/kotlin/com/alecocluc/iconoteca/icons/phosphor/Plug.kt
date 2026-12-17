package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Plug: ImageVector
    get() {
        if (_Plug != null) {
            return _Plug!!
        }
        _Plug = ImageVector.Builder(
            name = "Plug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 69.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineTo(192f, 106.34f)
                lineTo(149.66f, 64f)
                lineToRelative(37.17f, -37.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(144f, 58.34f)
                lineTo(114.83f, 29.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(118.34f, 44f)
                lineTo(62.54f, 99.8f)
                arcToRelative(36.05f, 36.05f, 0f, false, false, 0f, 50.91f)
                lineToRelative(18.55f, 18.54f)
                lineTo(29.17f, 221.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(51.92f, -51.92f)
                lineToRelative(18.54f, 18.55f)
                arcToRelative(36.06f, 36.06f, 0f, false, false, 50.91f, 0f)
                lineToRelative(55.8f, -55.8f)
                lineToRelative(9.17f, 9.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(197.66f, 112f)
                lineToRelative(37.17f, -37.17f)
                arcTo(4f, 4f, 0f, false, false, 234.83f, 69.17f)
                close()
                moveTo(150.54f, 187.8f)
                arcToRelative(28f, 28f, 0f, false, true, -39.59f, 0f)
                lineTo(68.2f, 145.05f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -39.59f)
                lineTo(124f, 49.66f)
                lineTo(206.34f, 132f)
                close()
            }
        }.build()
        return _Plug!!
    }

@Suppress("ObjectPropertyName")
private var _Plug: ImageVector? = null
