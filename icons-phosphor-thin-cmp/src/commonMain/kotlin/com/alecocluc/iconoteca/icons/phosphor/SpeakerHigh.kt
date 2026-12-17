package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SpeakerHigh: ImageVector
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
                moveTo(153.76f, 28.41f)
                arcToRelative(4f, 4f, 0f, false, false, -4.22f, 0.43f)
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
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 153.76f, 28.41f)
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
                lineToRelative(64f, -49.78f)
                close()
                moveToRelative(47f, -111.61f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 47.59f)
                arcToRelative(4f, 4f, 0f, true, true, -6f, -5.3f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -37f)
                arcToRelative(4f, 4f, 0f, false, true, 6f, -5.28f)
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
        return _SpeakerHigh!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerHigh: ImageVector? = null
