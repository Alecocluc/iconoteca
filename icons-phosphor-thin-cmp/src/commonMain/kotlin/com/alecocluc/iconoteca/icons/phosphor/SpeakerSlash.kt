package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SpeakerSlash: ImageVector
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
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(81f, 82.19f)
                lineTo(78.63f, 84f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(78.63f)
                lineToRelative(70.91f, 55.16f)
                arcTo(4.07f, 4.07f, 0f, false, false, 152f, 228f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 1.76f, -0.41f)
                arcTo(4f, 4f, 0f, false, false, 156f, 224f)
                verticalLineTo(164.75f)
                lineToRelative(49f, 53.94f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(28f, 160f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(76f)
                verticalLineToRelative(72f)
                horizontalLineTo(32f)
                arcTo(4f, 4f, 0f, false, true, 28f, 160f)
                close()
                moveToRelative(120f, 55.82f)
                lineTo(84f, 166f)
                verticalLineTo(90f)
                lineToRelative(2.35f, -1.83f)
                lineTo(148f, 156f)
                close()
                moveToRelative(41f, -69.3f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -37f)
                arcToRelative(4f, 4f, 0f, true, true, 6f, -5.29f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 47.59f)
                arcToRelative(4f, 4f, 0f, true, true, -6f, -5.29f)
                close()
                moveTo(109f, 65.45f)
                arcToRelative(4f, 4f, 0f, false, true, 0.7f, -5.61f)
                lineToRelative(39.85f, -31f)
                arcTo(4f, 4f, 0f, false, true, 156f, 32f)
                verticalLineToRelative(74.83f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(40.18f)
                lineToRelative(-33.39f, 26f)
                arcTo(4f, 4f, 0f, false, true, 109f, 65.45f)
                close()
                moveTo(244f, 128f)
                arcToRelative(75.88f, 75.88f, 0f, false, true, -19.35f, 50.67f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, -5.34f)
                arcToRelative(68f, 68f, 0f, false, false, 0f, -90.66f)
                arcToRelative(4f, 4f, 0f, false, true, 6f, -5.34f)
                arcTo(75.88f, 75.88f, 0f, false, true, 244f, 128f)
                close()
            }
        }.build()
        return _SpeakerSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSlash: ImageVector? = null
