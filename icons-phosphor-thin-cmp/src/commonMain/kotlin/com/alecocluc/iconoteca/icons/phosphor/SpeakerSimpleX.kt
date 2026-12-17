package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SpeakerSimpleX: ImageVector
    get() {
        if (_SpeakerSimpleX != null) {
            return _SpeakerSimpleX!!
        }
        _SpeakerSimpleX = ImageVector.Builder(
            name = "SpeakerSimpleX",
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
                moveTo(148f, 215.82f)
                lineToRelative(-65.54f, -51f)
                arcTo(4.06f, 4.06f, 0f, false, false, 80f, 164f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, 2.46f, -0.84f)
                lineToRelative(65.54f, -51f)
                close()
                moveToRelative(94.83f, -66.65f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(216f, 133.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(210.34f, 128f)
                lineToRelative(-21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(216f, 122.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(221.66f, 128f)
                close()
            }
        }.build()
        return _SpeakerSimpleX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleX: ImageVector? = null
