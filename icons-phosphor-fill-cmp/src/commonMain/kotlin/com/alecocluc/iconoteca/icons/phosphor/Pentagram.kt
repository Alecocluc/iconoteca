package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Pentagram: ImageVector
    get() {
        if (_Pentagram != null) {
            return _Pentagram!!
        }
        _Pentagram = ImageVector.Builder(
            name = "Pentagram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(58.48f, 134.73f)
                lineTo(22.66f, 109f)
                arcTo(16f, 16f, 0f, false, true, 32f, 80f)
                horizontalLineTo(76.24f)
                close()
                moveTo(53.15f, 203f)
                arcTo(15.75f, 15.75f, 0f, false, false, 59f, 220.88f)
                arcToRelative(15.74f, 15.74f, 0f, false, false, 18.77f, 0f)
                lineTo(114.3f, 194.6f)
                lineTo(66.94f, 160.52f)
                close()
                moveTo(143.23f, 19.26f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -30.45f, -0.05f)
                lineTo(98.25f, 64f)
                horizontalLineToRelative(59.5f)
                close()
                moveTo(162.94f, 80f)
                horizontalLineTo(93.06f)
                lineTo(72.12f, 144.54f)
                lineTo(128f, 184.75f)
                lineToRelative(55.88f, -40.21f)
                close()
                moveToRelative(76.24f, 11.06f)
                arcTo(15.75f, 15.75f, 0f, false, false, 224f, 80f)
                horizontalLineTo(179.76f)
                lineToRelative(17.76f, 54.74f)
                lineToRelative(35.85f, -25.8f)
                arcTo(15.74f, 15.74f, 0f, false, false, 239.18f, 91.05f)
                close()
                moveToRelative(-50.12f, 69.47f)
                lineTo(141.7f, 194.6f)
                lineToRelative(36.53f, 26.28f)
                arcTo(16f, 16f, 0f, false, false, 202.85f, 203f)
                close()
            }
        }.build()
        return _Pentagram!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagram: ImageVector? = null
