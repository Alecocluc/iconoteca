package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Waveform: ImageVector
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
                moveTo(60f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(88f, 20f)
                arcTo(12f, 12f, 0f, false, false, 76f, 32f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 88f, 20f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 128f, 52f)
                close()
                moveToRelative(40f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 168f, 84f)
                close()
                moveToRelative(40f, -16f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 208f, 68f)
                close()
            }
        }.build()
        return _Waveform!!
    }

@Suppress("ObjectPropertyName")
private var _Waveform: ImageVector? = null
