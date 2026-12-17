package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MicrophoneStage: ImageVector
    get() {
        if (_MicrophoneStage != null) {
            return _MicrophoneStage!!
        }
        _MicrophoneStage = ImageVector.Builder(
            name = "MicrophoneStage",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(115.06f, 46.36f)
                arcToRelative(4f, 4f, 0f, false, false, -6.11f, 0.54f)
                arcTo(71.54f, 71.54f, 0f, false, false, 96f, 88f)
                arcToRelative(73.29f, 73.29f, 0f, false, false, 0.63f, 9.42f)
                lineTo(27.12f, 192.22f)
                arcTo(15.93f, 15.93f, 0f, false, false, 28.71f, 213f)
                lineTo(43f, 227.29f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 20.78f, 1.59f)
                lineToRelative(94.81f, -69.53f)
                arcTo(73.29f, 73.29f, 0f, false, false, 168f, 160f)
                arcToRelative(71.54f, 71.54f, 0f, false, false, 41.09f, -12.93f)
                arcToRelative(4f, 4f, 0f, false, false, 0.54f, -6.11f)
                close()
                moveToRelative(2.61f, 103.28f)
                lineToRelative(-16f, 16f)
                arcToRelative(8f, 8f, 0f, true, true, -11.31f, -11.31f)
                lineToRelative(16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 11.31f)
                close()
                moveToRelative(109.4f, -20.56f)
                arcToRelative(4f, 4f, 0f, false, true, -6.12f, 0.54f)
                lineTo(126.38f, 35.05f)
                arcToRelative(4f, 4f, 0f, false, true, 0.54f, -6.12f)
                arcTo(71.93f, 71.93f, 0f, false, true, 227.07f, 129.08f)
                close()
            }
        }.build()
        return _MicrophoneStage!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneStage: ImageVector? = null
