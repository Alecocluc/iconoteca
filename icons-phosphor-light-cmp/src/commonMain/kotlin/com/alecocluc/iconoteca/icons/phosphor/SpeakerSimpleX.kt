package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerSimpleX: ImageVector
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
                moveTo(146f, 211.73f)
                lineTo(83.68f, 163.26f)
                arcTo(6f, 6f, 0f, false, false, 80f, 162f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 3.68f, -1.26f)
                lineTo(146f, 44.27f)
                close()
                moveToRelative(98.24f, -64f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(216f, 136.48f)
                lineToRelative(-19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(207.52f, 128f)
                lineToRelative(-19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(216f, 119.52f)
                lineToRelative(19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(224.48f, 128f)
                close()
            }
        }.build()
        return _SpeakerSimpleX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerSimpleX: ImageVector? = null
