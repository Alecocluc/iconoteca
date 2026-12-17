package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrophoneSlash: ImageVector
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
                moveTo(212.44f, 212f)
                lineTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(82f, 86.32f)
                verticalLineTo(128f)
                arcToRelative(46f, 46f, 0f, false, false, 72.24f, 37.78f)
                lineToRelative(13.53f, 14.89f)
                arcTo(66f, 66f, 0f, false, true, 62f, 128f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(78.09f, 78.09f, 0f, false, false, 72f, 77.75f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(205.75f)
                arcToRelative(77.68f, 77.68f, 0f, false, false, 41.86f, -16.18f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(128f, 162f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, -34f)
                verticalLineTo(99.52f)
                lineToRelative(52.07f, 57.28f)
                arcTo(33.92f, 33.92f, 0f, false, true, 128f, 162f)
                close()
                moveTo(88.86f, 39.83f)
                arcTo(46f, 46f, 0f, false, true, 174f, 64f)
                verticalLineToRelative(60.43f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(64f)
                arcTo(34f, 34f, 0f, false, false, 99.06f, 46.14f)
                arcToRelative(6f, 6f, 0f, true, true, -10.2f, -6.31f)
                close()
                moveTo(189.5f, 152f)
                arcToRelative(65.55f, 65.55f, 0f, false, false, 4.5f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(77.65f, 77.65f, 0f, false, true, -5.32f, 28.37f)
                arcToRelative(6f, 6f, 0f, false, true, -5.59f, 3.82f)
                arcTo(6f, 6f, 0f, false, true, 189.5f, 152f)
                close()
            }
        }.build()
        return _MicrophoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneSlash: ImageVector? = null
