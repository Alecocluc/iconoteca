package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SpeakerSimpleHigh: ImageVector
    get() {
        if (_SpeakerSimpleHigh != null) {
            return _SpeakerSimpleHigh!!
        }
        _SpeakerSimpleHigh = ImageVector.Builder(
            name = "SpeakerSimpleHigh",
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
                moveTo(140f, 199.47f)
                lineTo(87.37f, 158.53f)
                arcTo(12f, 12f, 0f, false, false, 80f, 156f)
                horizontalLineTo(36f)
                verticalLineTo(100f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 7.37f, -2.53f)
                lineTo(140f, 56.54f)
                close()
                moveTo(204f, 104f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(36f, -16f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _SpeakerSimpleHigh!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleHigh: ImageVector? = null
