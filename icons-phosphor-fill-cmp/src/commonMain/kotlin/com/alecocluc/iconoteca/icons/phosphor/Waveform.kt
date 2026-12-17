package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Waveform: ImageVector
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
                moveTo(64f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 64f, 96f)
                close()
                moveTo(96f, 24f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 24f)
                close()
                moveToRelative(40f, 32f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 136f, 56f)
                close()
                moveToRelative(40f, 32f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 176f, 88f)
                close()
                moveToRelative(40f, -16f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 216f, 72f)
                close()
            }
        }.build()
        return _Waveform!!
    }

@Suppress("ObjectPropertyName")
private var _Waveform: ImageVector? = null
