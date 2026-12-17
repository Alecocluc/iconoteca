package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrophoneSlash: ImageVector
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
                moveTo(211f, 213.31f)
                lineTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(84f, 85.55f)
                verticalLineTo(128f)
                arcToRelative(44f, 44f, 0f, false, false, 70.52f, 35.11f)
                lineToRelative(16.17f, 17.8f)
                arcTo(68f, 68f, 0f, false, true, 60f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(76.09f, 76.09f, 0f, false, false, 72f, 75.89f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(203.89f)
                arcToRelative(75.76f, 75.76f, 0f, false, false, 44.09f, -17f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(128f, 164f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(94.35f)
                lineToRelative(57.1f, 62.81f)
                arcTo(35.9f, 35.9f, 0f, false, true, 128f, 164f)
                close()
                moveTo(90.56f, 40.88f)
                arcTo(44f, 44f, 0f, false, true, 172f, 64f)
                verticalLineToRelative(60.43f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(64f)
                arcTo(36f, 36f, 0f, false, false, 97.36f, 45.09f)
                arcToRelative(4f, 4f, 0f, true, true, -6.8f, -4.21f)
                close()
                moveTo(191.37f, 152.73f)
                arcTo(67.81f, 67.81f, 0f, false, false, 196f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(75.64f, 75.64f, 0f, false, true, -5.18f, 27.64f)
                arcToRelative(4f, 4f, 0f, false, true, -3.73f, 2.54f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, -1.45f, -0.27f)
                arcTo(4f, 4f, 0f, false, true, 191.37f, 152.73f)
                close()
            }
        }.build()
        return _MicrophoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneSlash: ImageVector? = null
