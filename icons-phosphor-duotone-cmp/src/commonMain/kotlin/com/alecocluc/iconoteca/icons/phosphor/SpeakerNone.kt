package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SpeakerNone: ImageVector
    get() {
        if (_SpeakerNone != null) {
            return _SpeakerNone!!
        }
        _SpeakerNone = ImageVector.Builder(
            name = "SpeakerNone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 88f)
                verticalLineToRelative(80f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.51f, 24.81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.42f, 0.88f)
                lineTo(77.25f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, 54.31f)
                arcTo(8f, 8f, 0f, false, false, 160f, 224f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 155.51f, 24.81f)
                close()
                moveTo(32f, 96f)
                horizontalLineTo(72f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                close()
                moveTo(144f, 207.64f)
                lineTo(88f, 164.07f)
                verticalLineTo(91.94f)
                lineToRelative(56f, -43.58f)
                close()
            }
        }.build()
        return _SpeakerNone!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerNone: ImageVector? = null
