package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrophoneStage: ImageVector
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
                moveTo(168f, 20f)
                arcToRelative(68.08f, 68.08f, 0f, false, false, -68f, 68f)
                arcToRelative(67.19f, 67.19f, 0f, false, false, 0.82f, 10.49f)
                lineTo(30.34f, 194.59f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 1.2f, 15.58f)
                lineToRelative(14.29f, 14.3f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 15.58f, 1.19f)
                lineToRelative(96.11f, -70.48f)
                arcTo(68f, 68f, 0f, true, false, 168f, 20f)
                close()
                moveToRelative(60f, 68f)
                arcToRelative(59.7f, 59.7f, 0f, false, true, -14.87f, 39.47f)
                lineTo(128.54f, 42.87f)
                arcTo(59.94f, 59.94f, 0f, false, true, 228f, 88f)
                close()
                moveTo(56.68f, 219.21f)
                arcToRelative(4f, 4f, 0f, false, true, -5.2f, -0.4f)
                lineTo(37.19f, 204.52f)
                arcToRelative(4f, 4f, 0f, false, true, -0.4f, -5.2f)
                lineToRelative(66.46f, -90.62f)
                arcToRelative(68.31f, 68.31f, 0f, false, false, 44.05f, 44.05f)
                close()
                moveTo(108f, 88f)
                arcToRelative(59.77f, 59.77f, 0f, false, true, 14.87f, -39.47f)
                lineToRelative(84.6f, 84.6f)
                arcTo(60f, 60f, 0f, false, true, 108f, 88f)
                close()
                moveToRelative(-1.17f, 61.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.65f)
                lineToRelative(-8f, 8f)
                arcToRelative(4f, 4f, 0f, true, true, -5.65f, -5.65f)
                lineToRelative(8f, -8f)
                arcTo(4f, 4f, 0f, false, true, 106.84f, 149.16f)
                close()
            }
        }.build()
        return _MicrophoneStage!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneStage: ImageVector? = null
