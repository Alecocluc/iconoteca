package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SpeakerX: ImageVector
    get() {
        if (_SpeakerX != null) {
            return _SpeakerX!!
        }
        _SpeakerX = ImageVector.Builder(
            name = "SpeakerX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.51f, 24.81f)
                arcToRelative(8f, 8f, 0f, false, false, -8.42f, 0.88f)
                lineTo(77.25f, 80f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(77.25f)
                lineToRelative(69.84f, 54.31f)
                arcTo(8f, 8f, 0f, false, false, 160f, 224f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 155.51f, 24.81f)
                close()
                moveTo(32f, 96f)
                horizontalLineTo(72f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                close()
                moveTo(144f, 207.64f)
                lineTo(88f, 164.09f)
                verticalLineTo(91.91f)
                lineToRelative(56f, -43.55f)
                close()
                moveToRelative(101.66f, -61.3f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(216f, 139.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(204.69f, 128f)
                lineToRelative(-18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(216f, 116.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(227.31f, 128f)
                close()
            }
        }.build()
        return _SpeakerX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerX: ImageVector? = null
