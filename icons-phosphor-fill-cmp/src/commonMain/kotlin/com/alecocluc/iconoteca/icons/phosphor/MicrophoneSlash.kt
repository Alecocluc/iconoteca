package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MicrophoneSlash: ImageVector
    get() {
        if (_MicrophoneSlash != null) {
            return _MicrophoneSlash!!
        }
        _MicrophoneSlash = ImageVector.Builder(
            name = "MicrophoneSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.38f, 221.92f)
                arcToRelative(8f, 8f, 0f, false, true, -11.3f, -0.54f)
                lineToRelative(-26.46f, -29.1f)
                arcTo(79.74f, 79.74f, 0f, false, true, 136f, 207.59f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(207.6f)
                arcTo(80.11f, 80.11f, 0f, false, true, 48f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(64f, 64f, 0f, false, false, 100.79f, 52.36f)
                lineToRelative(-10.88f, -12f)
                arcTo(48f, 48f, 0f, false, true, 80f, 128f)
                verticalLineTo(87.09f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                lineToRelative(160f, 176f)
                arcTo(8f, 8f, 0f, false, true, 213.38f, 221.92f)
                close()
                moveToRelative(-51.3f, -92.11f)
                arcTo(8f, 8f, 0f, false, false, 176f, 124.43f)
                verticalLineTo(64f)
                arcTo(48f, 48f, 0f, false, false, 87.16f, 38.78f)
                arcTo(8f, 8f, 0f, false, false, 88f, 48.37f)
                close()
                moveToRelative(30.1f, 31.83f)
                arcToRelative(8f, 8f, 0f, false, false, 10.36f, -4.55f)
                arcTo(79.62f, 79.62f, 0f, false, false, 208f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(63.71f, 63.71f, 0f, false, true, -4.36f, 23.27f)
                arcTo(8f, 8f, 0f, false, false, 192.18f, 161.64f)
                close()
            }
        }.build()
        return _MicrophoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneSlash: ImageVector? = null
