package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerOff20: ImageVector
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
                curveTo(2.67f, 6f, 2f, 6.67f, 2f, 7.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.13f)
                lineToRelative(3.87f, 3.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.68f, -0.74f)
                verticalLineToRelative(-4.28f)
                lineToRelative(5.15f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.56f, -2.57f)
                lineTo(2.85f, 2.15f)
                close()
                moveToRelative(13.11f, 2.52f)
                arcToRelative(8f, 8f, 0f, false, true, 0.66f, 9.83f)
                lineToRelative(-0.73f, -0.73f)
                arcToRelative(7f, 7f, 0f, false, false, -0.68f, -8.44f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.75f, -0.66f)
                close()
                moveToRelative(-1.2f, 2.58f)
                curveToRelative(1f, 1.74f, 0.95f, 3.8f, 0.04f, 5.43f)
                lineToRelative(-0.74f, -0.74f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.17f, -4.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.87f, -0.5f)
                close()
                moveTo(12f, 3.01f)
                verticalLineToRelative(6.87f)
                lineTo(7.25f, 5.13f)
                lineToRelative(3.07f, -2.86f)
                arcToRelative(1f, 1f, 0f, false, true, 1.68f, 0.74f)
                close()
            }
        }.build()
        return _SpeakerOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerOff20: ImageVector? = null
