package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrophoneSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 64f)
                verticalLineToRelative(64f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineToRelative(0f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                verticalLineTo(64f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, -40f)
                horizontalLineToRelative(0f)
                arcTo(40f, 40f, 0f, false, true, 168f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                lineToRelative(-160f, -176f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(80f, 87.09f)
                verticalLineTo(128f)
                arcToRelative(48f, 48f, 0f, false, false, 73.91f, 40.4f)
                lineToRelative(10.88f, 12f)
                arcTo(64f, 64f, 0f, false, true, 64f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(80.11f, 80.11f, 0f, false, false, 72f, 79.6f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(207.59f)
                arcToRelative(79.74f, 79.74f, 0f, false, false, 39.62f, -15.31f)
                lineToRelative(26.46f, 29.1f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(128f, 160f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(104.69f)
                lineToRelative(46.92f, 51.62f)
                arcTo(32f, 32f, 0f, false, true, 128f, 160f)
                close()
                moveTo(87.16f, 38.78f)
                arcTo(48f, 48f, 0f, false, true, 176f, 64f)
                verticalLineToRelative(60.43f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(64f)
                arcToRelative(32f, 32f, 0f, false, false, -59.24f, -16.81f)
                arcToRelative(8f, 8f, 0f, true, true, -13.6f, -8.41f)
                close()
                moveTo(187.64f, 151.27f)
                arcTo(63.71f, 63.71f, 0f, false, false, 192f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(79.62f, 79.62f, 0f, false, true, -5.46f, 29.09f)
                arcToRelative(8f, 8f, 0f, true, true, -14.9f, -5.82f)
                close()
            }
        }.build()
        return _MicrophoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneSlash: ImageVector? = null
