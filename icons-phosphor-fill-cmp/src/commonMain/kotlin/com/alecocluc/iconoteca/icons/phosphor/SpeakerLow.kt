package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SpeakerLow: ImageVector
    get() {
        if (_SpeakerLow != null) {
            return _SpeakerLow!!
        }
        _SpeakerLow = ImageVector.Builder(
            name = "SpeakerLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 128f)
                arcToRelative(39.93f, 39.93f, 0f, false, true, -10f, 26.46f)
                arcToRelative(8f, 8f, 0f, false, true, -12f, -10.58f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -31.72f)
                arcToRelative(8f, 8f, 0f, false, true, 12f, -10.58f)
                arcTo(40f, 40f, 0f, false, true, 208f, 128f)
                close()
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
                moveTo(72f, 96f)
                horizontalLineTo(32f)
                verticalLineToRelative(64f)
                horizontalLineTo(72f)
                close()
            }
        }.build()
        return _SpeakerLow!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerLow: ImageVector? = null
