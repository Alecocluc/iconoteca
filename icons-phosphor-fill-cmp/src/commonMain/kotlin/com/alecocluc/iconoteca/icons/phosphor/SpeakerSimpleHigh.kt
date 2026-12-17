package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SpeakerSimpleHigh: ImageVector
    get() {
        if (_SpeakerSimpleHigh != null) {
            return _SpeakerSimpleHigh!!
        }
        _SpeakerSimpleHigh = ImageVector.Builder(
            name = "SpeakerSimpleHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 32f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -12.91f, 6.31f)
                lineTo(77.25f, 176f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, true, 32f, 80f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, -54.31f)
                arcTo(8f, 8f, 0f, false, true, 160f, 32f)
                close()
                moveToRelative(32f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(104f)
                arcTo(8f, 8f, 0f, false, false, 192f, 96f)
                close()
                moveToRelative(32f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 224f, 80f)
                close()
            }
        }.build()
        return _SpeakerSimpleHigh!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleHigh: ImageVector? = null
