package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrophoneSlash: ImageVector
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
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(76f, 88.64f)
                verticalLineTo(120f)
                arcToRelative(52f, 52f, 0f, false, false, 72.11f, 48f)
                lineToRelative(11.26f, 12.39f)
                arcTo(67.34f, 67.34f, 0f, false, true, 128f, 188f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, -68f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(92.14f, 92.14f, 0f, false, false, 80f, 91.22f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(211.23f)
                arcToRelative(90.39f, 90.39f, 0f, false, false, 35.92f, -12.68f)
                lineToRelative(23.2f, 25.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(128f, 148f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineToRelative(-5f)
                lineToRelative(29.9f, 32.89f)
                curveTo(129.27f, 148f, 128.64f, 148f, 128f, 148f)
                close()
                moveTo(90.67f, 45.27f)
                arcToRelative(12f, 12f, 0f, false, true, -0.48f, -17f)
                arcTo(52f, 52f, 0f, false, true, 180f, 64f)
                verticalLineToRelative(48.54f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                verticalLineTo(64f)
                arcToRelative(28f, 28f, 0f, false, false, -48.36f, -19.22f)
                arcTo(12f, 12f, 0f, false, true, 90.67f, 45.27f)
                close()
                moveTo(191f, 145.58f)
                arcTo(67.63f, 67.63f, 0f, false, false, 196f, 120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(91.48f, 91.48f, 0f, false, true, -6.74f, 34.61f)
                arcToRelative(12f, 12f, 0f, false, true, -22.23f, -9f)
                close()
            }
        }.build()
        return _MicrophoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneSlash: ImageVector? = null
