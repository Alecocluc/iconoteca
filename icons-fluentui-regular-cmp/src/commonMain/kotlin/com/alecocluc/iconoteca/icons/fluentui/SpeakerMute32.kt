package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerMute32: ImageVector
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
                moveTo(18f, 5.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.13f, -0.88f)
                lineToRelative(-4.7f, 4.7f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.58f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(3.76f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(4.7f, 4.69f)
                curveToRelative(0.78f, 0.79f, 2.13f, 0.23f, 2.13f, -0.88f)
                verticalLineTo(5.6f)
                close()
                moveToRelative(-5.41f, 5.23f)
                lineTo(16f, 7.4f)
                verticalLineTo(24.6f)
                lineToRelative(-3.41f, -3.42f)
                arcTo(4f, 4f, 0f, false, false, 9.76f, 20f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.76f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                close()
                moveToRelative(10.12f, 1.46f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineTo(23.6f, 16f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(25f, 17.42f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(26.42f, 16f)
                lineToRelative(2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineTo(25f, 14.58f)
                lineToRelative(-2.3f, -2.3f)
                close()
            }
        }.build()
        return _SpeakerMute32!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerMute32: ImageVector? = null
