package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SpeakerSimpleNone: ImageVector
    get() {
        if (_SpeakerSimpleNone != null) {
            return _SpeakerSimpleNone!!
        }
        _SpeakerSimpleNone = ImageVector.Builder(
            name = "SpeakerSimpleNone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.52f, 24.81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.43f, 0.88f)
                lineTo(77.25f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, 54.31f)
                arcTo(7.94f, 7.94f, 0f, false, false, 152f, 232f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 155.52f, 24.81f)
                close()
            }
        }.build()
        return _SpeakerSimpleNone!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleNone: ImageVector? = null
