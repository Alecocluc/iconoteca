package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerHigh: ImageVector
    get() {
        if (_SpeakerHigh != null) {
            return _SpeakerHigh!!
        }
        _SpeakerHigh = ImageVector.Builder(
            name = "SpeakerHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(154.64f, 26.61f)
                arcToRelative(6f, 6f, 0f, false, false, -6.32f, 0.65f)
                lineTo(77.94f, 82f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(77.94f)
                lineToRelative(70.38f, 54.74f)
                arcTo(6f, 6f, 0f, false, false, 158f, 224f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 154.64f, 26.61f)
                close()
                moveTo(30f, 160f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(74f)
                verticalLineToRelative(68f)
                horizontalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 30f, 160f)
                close()
                moveToRelative(116f, 51.73f)
                lineTo(86f, 165.07f)
                verticalLineTo(90.93f)
                lineToRelative(60f, -46.66f)
                close()
                moveToRelative(50.53f, -108.85f)
                arcToRelative(38f, 38f, 0f, false, true, 0f, 50.24f)
                arcToRelative(6f, 6f, 0f, true, true, -9f, -7.94f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, -34.37f)
                arcToRelative(6f, 6f, 0f, false, true, 9f, -7.93f)
                close()
                moveTo(246f, 128f)
                arcToRelative(77.86f, 77.86f, 0f, false, true, -19.86f, 52f)
                arcToRelative(6f, 6f, 0f, true, true, -8.94f, -8f)
                arcToRelative(66f, 66f, 0f, false, false, 0f, -88f)
                arcToRelative(6f, 6f, 0f, true, true, 8.94f, -8f)
                arcTo(77.86f, 77.86f, 0f, false, true, 246f, 128f)
                close()
            }
        }.build()
        return _SpeakerHigh!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerHigh: ImageVector? = null
