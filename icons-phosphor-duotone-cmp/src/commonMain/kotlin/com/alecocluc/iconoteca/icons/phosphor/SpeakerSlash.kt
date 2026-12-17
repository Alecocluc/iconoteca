package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SpeakerSlash: ImageVector
    get() {
        if (_SpeakerSlash != null) {
            return _SpeakerSlash!!
        }
        _SpeakerSlash = ImageVector.Builder(
            name = "SpeakerSlash",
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
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(73.55f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, 54.31f)
                arcTo(8f, 8f, 0f, false, false, 160f, 224f)
                verticalLineTo(175.09f)
                lineToRelative(42.08f, 46.29f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(32f, 96f)
                horizontalLineTo(72f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                close()
                moveTo(144f, 207.64f)
                lineTo(88f, 164.09f)
                verticalLineTo(95.89f)
                lineToRelative(56f, 61.6f)
                close()
                moveToRelative(42f, -63.77f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -31.72f)
                arcToRelative(8f, 8f, 0f, true, true, 12f, -10.57f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, 52.88f)
                arcToRelative(8f, 8f, 0f, false, true, -12f, -10.59f)
                close()
                moveToRelative(-80.16f, -76f)
                arcToRelative(8f, 8f, 0f, false, true, 1.4f, -11.23f)
                lineToRelative(39.85f, -31f)
                arcTo(8f, 8f, 0f, false, true, 160f, 32f)
                verticalLineToRelative(74.83f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48.36f)
                lineToRelative(-26.94f, 21f)
                arcTo(8f, 8f, 0f, false, true, 105.84f, 67.91f)
                close()
                moveTo(248f, 128f)
                arcToRelative(79.9f, 79.9f, 0f, false, true, -20.37f, 53.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.92f, -10.67f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, -85.33f)
                arcToRelative(8f, 8f, 0f, true, true, 11.92f, -10.67f)
                arcTo(79.83f, 79.83f, 0f, false, true, 248f, 128f)
                close()
            }
        }.build()
        return _SpeakerSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSlash: ImageVector? = null
