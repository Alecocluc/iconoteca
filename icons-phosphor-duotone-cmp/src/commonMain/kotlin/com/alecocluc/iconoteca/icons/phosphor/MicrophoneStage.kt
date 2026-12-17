package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrophoneStage: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(156.5f, 151f)
                lineTo(59f, 222.45f)
                arcToRelative(8f, 8f, 0f, false, true, -10.38f, -0.79f)
                lineToRelative(-14.3f, -14.3f)
                arcTo(8f, 8f, 0f, false, true, 33.55f, 197f)
                lineTo(105f, 99.5f)
                lineToRelative(0f, 0f)
                arcTo(64f, 64f, 0f, false, false, 156.48f, 151f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 16f)
                arcTo(72.07f, 72.07f, 0f, false, false, 96f, 88f)
                arcToRelative(73.29f, 73.29f, 0f, false, false, 0.63f, 9.42f)
                lineTo(27.12f, 192.22f)
                arcTo(15.93f, 15.93f, 0f, false, false, 28.71f, 213f)
                lineTo(43f, 227.29f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 20.78f, 1.59f)
                lineToRelative(94.81f, -69.53f)
                arcTo(73.29f, 73.29f, 0f, false, false, 168f, 160f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, -144f)
                close()
                moveToRelative(56f, 72f)
                arcToRelative(55.72f, 55.72f, 0f, false, true, -11.16f, 33.52f)
                lineTo(134.49f, 43.16f)
                arcTo(56f, 56f, 0f, false, true, 224f, 88f)
                close()
                moveTo(54.32f, 216f)
                lineTo(40f, 201.68f)
                lineTo(102.14f, 117f)
                arcTo(72.37f, 72.37f, 0f, false, false, 139f, 153.86f)
                close()
                moveTo(112f, 88f)
                arcToRelative(55.67f, 55.67f, 0f, false, true, 11.16f, -33.51f)
                lineToRelative(78.34f, 78.34f)
                arcTo(56f, 56f, 0f, false, true, 112f, 88f)
                close()
                moveToRelative(-2.35f, 58.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.31f)
                lineToRelative(-8f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, -11.31f, -11.31f)
                lineToRelative(8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 109.67f, 146.33f)
                close()
            }
        }.build()
        return _MicrophoneStage!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneStage: ImageVector? = null
