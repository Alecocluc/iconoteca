package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Waveform: ImageVector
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
                moveTo(52f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(88f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 88f, 28f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 128f, 60f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 168f, 92f)
                close()
                moveToRelative(40f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, false, 208f, 76f)
                close()
            }
        }.build()
        return _Waveform!!
    }

@Suppress("ObjectPropertyName")
private var _Waveform: ImageVector? = null
