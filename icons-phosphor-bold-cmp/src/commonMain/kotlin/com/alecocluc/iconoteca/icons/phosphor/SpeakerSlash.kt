package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerSlash: ImageVector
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
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(64.51f, 76f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(75.88f)
                lineToRelative(68.75f, 53.47f)
                arcTo(12f, 12f, 0f, false, false, 164f, 224f)
                verticalLineTo(185.44f)
                lineToRelative(35.12f, 38.63f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(36f, 100f)
                horizontalLineTo(68f)
                verticalLineToRelative(56f)
                horizontalLineTo(36f)
                close()
                moveToRelative(104f, 99.46f)
                lineTo(92f, 162.13f)
                verticalLineTo(106.24f)
                lineTo(140f, 159f)
                close()
                moveToRelative(-31f, -134f)
                arcToRelative(12f, 12f, 0f, false, true, 2.11f, -16.84f)
                lineToRelative(33.51f, -26.07f)
                arcTo(12f, 12f, 0f, false, true, 164f, 32f)
                verticalLineTo(94.94f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56.54f)
                lineToRelative(-14.15f, 11f)
                arcTo(12f, 12f, 0f, false, true, 109f, 65.44f)
                close()
                moveToRelative(74f, 49.35f)
                arcToRelative(12f, 12f, 0f, false, true, 18f, -15.85f)
                arcToRelative(44f, 44f, 0f, false, true, 5.55f, 50.21f)
                arcToRelative(12f, 12f, 0f, false, true, -21f, -11.55f)
                arcTo(19.67f, 19.67f, 0f, false, false, 188f, 128f)
                arcTo(20f, 20f, 0f, false, false, 183f, 114.79f)
                close()
                moveTo(252f, 128f)
                arcToRelative(84.18f, 84.18f, 0f, false, true, -19.11f, 53.35f)
                arcToRelative(12f, 12f, 0f, true, true, -18.53f, -15.25f)
                arcTo(60f, 60f, 0f, false, false, 212.73f, 88f)
                arcToRelative(12f, 12f, 0f, true, true, 17.88f, -16f)
                arcTo(83.87f, 83.87f, 0f, false, true, 252f, 128f)
                close()
            }
        }.build()
        return _SpeakerSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSlash: ImageVector? = null
