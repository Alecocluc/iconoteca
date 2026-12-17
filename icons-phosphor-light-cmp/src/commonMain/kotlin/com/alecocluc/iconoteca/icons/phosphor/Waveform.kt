package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Waveform: ImageVector
    get() {
        if (_Waveform != null) {
            return _Waveform!!
        }
        _Waveform = ImageVector.Builder(
            name = "Waveform",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(54f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(88f, 26f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 88f, 26f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 128f, 58f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 168f, 90f)
                close()
                moveToRelative(40f, -16f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(80f)
                arcTo(6f, 6f, 0f, false, false, 208f, 74f)
                close()
            }
        }.build()
        return _Waveform!!
    }

@Suppress("ObjectPropertyName")
private var _Waveform: ImageVector? = null
