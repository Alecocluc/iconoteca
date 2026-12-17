package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrophoneStage: ImageVector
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
                moveTo(168f, 12f)
                arcTo(75.9f, 75.9f, 0f, false, false, 92.49f, 96.33f)
                lineTo(23.91f, 189.85f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 2f, 26f)
                lineToRelative(14.29f, 14.29f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 26f, 2f)
                lineToRelative(93.52f, -68.58f)
                arcTo(76f, 76f, 0f, true, false, 168f, 12f)
                close()
                moveToRelative(52f, 76f)
                arcToRelative(51.66f, 51.66f, 0f, false, true, -7.75f, 27.27f)
                lineTo(140.74f, 43.75f)
                arcTo(52f, 52f, 0f, false, true, 220f, 88f)
                close()
                moveTo(54.72f, 210.71f)
                lineToRelative(-9.43f, -9.43f)
                lineToRelative(56.19f, -76.63f)
                arcToRelative(76.46f, 76.46f, 0f, false, false, 29.87f, 29.87f)
                close()
                moveTo(116f, 88f)
                arcToRelative(51.63f, 51.63f, 0f, false, true, 7.75f, -27.27f)
                lineToRelative(71.51f, 71.51f)
                arcTo(52f, 52f, 0f, false, true, 116f, 88f)
                close()
            }
        }.build()
        return _MicrophoneStage!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneStage: ImageVector? = null
