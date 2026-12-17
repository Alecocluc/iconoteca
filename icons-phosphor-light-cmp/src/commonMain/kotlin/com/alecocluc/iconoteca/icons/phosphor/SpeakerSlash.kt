package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerSlash: ImageVector
    get() {
        if (_SpeakerSlash != null) {
            return _SpeakerSlash!!
        }
        _SpeakerSlash = ImageVector.Builder(
            name = "SpeakerSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(78f, 81.94f)
                lineToRelative(-0.08f, 0.06f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(77.94f)
                lineToRelative(70.38f, 54.74f)
                arcTo(6f, 6f, 0f, false, false, 158f, 224f)
                verticalLineTo(169.92f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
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
                lineToRelative(0.11f, -0.08f)
                lineTo(146f, 156.72f)
                close()
                moveToRelative(41.5f, -66.53f)
                arcToRelative(26f, 26f, 0f, false, false, 0f, -34.37f)
                arcToRelative(6f, 6f, 0f, true, true, 9f, -7.93f)
                arcToRelative(38f, 38f, 0f, false, true, 0f, 50.24f)
                arcToRelative(6f, 6f, 0f, false, true, -9f, -7.94f)
                close()
                moveTo(107.41f, 66.68f)
                arcToRelative(6f, 6f, 0f, false, true, 1.06f, -8.42f)
                lineToRelative(39.85f, -31f)
                arcTo(6f, 6f, 0f, false, true, 158f, 32f)
                verticalLineToRelative(74.83f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(44.27f)
                lineTo(115.83f, 67.73f)
                arcTo(6f, 6f, 0f, false, true, 107.41f, 66.68f)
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
        return _SpeakerSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSlash: ImageVector? = null
