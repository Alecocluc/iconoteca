package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Waveform: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 96f)
                verticalLineToRelative(64f)
                horizontalLineTo(48f)
                verticalLineTo(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(88f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 88f, 24f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 128f, 56f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 168f, 88f)
                close()
                moveToRelative(40f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 208f, 72f)
                close()
            }
        }.build()
        return _Waveform!!
    }

@Suppress("ObjectPropertyName")
private var _Waveform: ImageVector? = null
