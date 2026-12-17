package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrophoneStage: ImageVector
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
                moveTo(168f, 18f)
                arcTo(69.94f, 69.94f, 0f, false, false, 98.74f, 98f)
                lineToRelative(-70f, 95.46f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, 1.39f, 18.17f)
                lineToRelative(14.3f, 14.3f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, 18.17f, 1.39f)
                lineToRelative(95.46f, -70f)
                arcTo(70f, 70f, 0f, true, false, 168f, 18f)
                close()
                moveToRelative(58f, 70f)
                arcToRelative(57.65f, 57.65f, 0f, false, true, -13f, 36.52f)
                lineTo(131.49f, 43f)
                arcTo(57.95f, 57.95f, 0f, false, true, 226f, 88f)
                close()
                moveTo(55.5f, 217.59f)
                arcToRelative(2f, 2f, 0f, false, true, -2.6f, -0.2f)
                lineTo(38.61f, 203.1f)
                arcToRelative(2f, 2f, 0f, false, true, -0.2f, -2.6f)
                lineToRelative(64.22f, -87.56f)
                arcToRelative(70.32f, 70.32f, 0f, false, false, 40.44f, 40.43f)
                close()
                moveTo(110f, 88f)
                arcToRelative(57.73f, 57.73f, 0f, false, true, 13f, -36.52f)
                lineTo(204.53f, 133f)
                arcTo(58f, 58f, 0f, false, true, 110f, 88f)
                close()
                moveToRelative(-1.75f, 59.75f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.49f)
                lineToRelative(-8f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, -8.49f, -8.49f)
                lineToRelative(8f, -8f)
                arcTo(6f, 6f, 0f, false, true, 108.26f, 147.74f)
                close()
            }
        }.build()
        return _MicrophoneStage!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneStage: ImageVector? = null
