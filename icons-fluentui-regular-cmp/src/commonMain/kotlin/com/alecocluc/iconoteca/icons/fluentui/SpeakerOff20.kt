package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerOff20: ImageVector
    get() {
        if (_SpeakerOff20 != null) {
            return _SpeakerOff20!!
        }
        _SpeakerOff20 = ImageVector.Builder(
            name = "SpeakerOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.29f, 6f)
                horizontalLineTo(3.5f)
                curveTo(2.68f, 6f, 2f, 6.67f, 2f, 7.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.68f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.34f, 0.13f)
                lineToRelative(3.88f, 3.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.68f, -0.74f)
                verticalLineTo(12.7f)
                lineToRelative(5.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.56f, -2.57f)
                lineTo(2.85f, 2.15f)
                close()
                moveTo(11f, 11.7f)
                verticalLineTo(17f)
                lineToRelative(-3.88f, -3.6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.1f, 13f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.6f)
                lineToRelative(0.18f, -0.01f)
                lineTo(11f, 11.7f)
                close()
                moveTo(11f, 3f)
                verticalLineToRelative(5.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.68f, -0.74f)
                lineTo(7.24f, 5.12f)
                lineToRelative(0.71f, 0.71f)
                lineTo(11f, 3.01f)
                close()
                moveToRelative(3.06f, 8.94f)
                lineToRelative(0.74f, 0.74f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.04f, -5.43f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.86f, 0.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0.16f, 4.19f)
                close()
                moveToRelative(1.84f, 1.84f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(8f, 8f, 0f, false, false, -0.66f, -9.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.74f, 0.66f)
                arcToRelative(7f, 7f, 0f, false, true, 0.68f, 8.45f)
                close()
            }
        }.build()
        return _SpeakerOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerOff20: ImageVector? = null
