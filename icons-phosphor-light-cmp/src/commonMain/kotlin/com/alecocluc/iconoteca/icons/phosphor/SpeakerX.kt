package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerX: ImageVector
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
                moveTo(30f, 160f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(74f)
                verticalLineToRelative(68f)
                horizontalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 30f, 160f)
                close()
                moveToRelative(116f, 51.73f)
                lineTo(86f, 165.06f)
                verticalLineTo(90.94f)
                lineToRelative(60f, -46.67f)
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
        return _SpeakerX!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerX: ImageVector? = null
