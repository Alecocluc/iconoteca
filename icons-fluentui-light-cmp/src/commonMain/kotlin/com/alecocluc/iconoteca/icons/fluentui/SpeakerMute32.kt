package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.SpeakerMute32: ImageVector
    get() {
        if (_SpeakerMute32 != null) {
            return _SpeakerMute32!!
        }
        _SpeakerMute32 = ImageVector.Builder(
            name = "SpeakerMute32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.3f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.7f, 0.7f)
                verticalLineToRelative(21.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.7f, 0.7f)
                lineToRelative(-4.77f, -4.77f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.76f, 22f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(3.76f)
                curveToRelative(0.66f, 0f, 1.3f, -0.26f, 1.77f, -0.73f)
                lineToRelative(4.76f, -4.77f)
                close()
                moveToRelative(-4.07f, 5.47f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9.76f, 11f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.76f)
                curveToRelative(0.93f, 0f, 1.82f, 0.37f, 2.47f, 1.03f)
                lineTo(17f, 26.79f)
                verticalLineTo(5.21f)
                lineToRelative(-4.77f, 4.76f)
                close()
                moveToRelative(15.92f, 2.18f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(25.71f, 16f)
                lineToRelative(3.14f, 3.15f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.07f, -0.07f)
                lineTo(25f, 16.71f)
                lineToRelative(-3.15f, 3.14f)
                lineToRelative(-0.07f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.07f, -0.07f)
                lineTo(24.29f, 16f)
                lineToRelative(-3.14f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(25f, 15.29f)
                lineToRelative(3.15f, -3.14f)
                close()
            }
        }.build()
        return _SpeakerMute32!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerMute32: ImageVector? = null
