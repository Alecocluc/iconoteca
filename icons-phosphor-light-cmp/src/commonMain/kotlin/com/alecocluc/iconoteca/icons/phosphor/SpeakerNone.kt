package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpeakerNone: ImageVector
    get() {
        if (_SpeakerNone != null) {
            return _SpeakerNone!!
        }
        _SpeakerNone = ImageVector.Builder(
            name = "SpeakerNone",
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
            }
        }.build()
        return _SpeakerNone!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerNone: ImageVector? = null
