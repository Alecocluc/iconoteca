package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerHigh: ImageVector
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
                moveTo(157.27f, 21.22f)
                arcToRelative(12f, 12f, 0f, false, false, -12.64f, 1.31f)
                lineTo(75.88f, 76f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(75.88f)
                lineToRelative(68.75f, 53.47f)
                arcTo(12f, 12f, 0f, false, false, 164f, 224f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 157.27f, 21.22f)
                close()
                moveTo(36f, 100f)
                horizontalLineTo(68f)
                verticalLineToRelative(56f)
                horizontalLineTo(36f)
                close()
                moveToRelative(104f, 99.46f)
                lineTo(92f, 162.13f)
                verticalLineTo(93.87f)
                lineToRelative(48f, -37.33f)
                close()
                moveTo(212f, 128f)
                arcToRelative(44f, 44f, 0f, false, true, -11f, 29.11f)
                arcToRelative(12f, 12f, 0f, true, true, -18f, -15.88f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -26.43f)
                arcToRelative(12f, 12f, 0f, false, true, 18f, -15.86f)
                arcTo(43.94f, 43.94f, 0f, false, true, 212f, 128f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(83.87f, 83.87f, 0f, false, true, -21.39f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -17.89f, -16f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, -80f)
                arcToRelative(12f, 12f, 0f, true, true, 17.88f, -16f)
                arcTo(83.87f, 83.87f, 0f, false, true, 252f, 128f)
                close()
            }
        }.build()
        return _SpeakerHigh!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerHigh: ImageVector? = null
