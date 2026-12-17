package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SpeakerMute16: ImageVector
    get() {
        if (_SpeakerMute16 != null) {
            return _SpeakerMute16!!
        }
        _SpeakerMute16 = ImageVector.Builder(
            name = "SpeakerMute16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.36f)
                lineTo(5.22f, 5f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 5f, 2f, 5.66f, 2f, 6.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.72f)
                lineToRelative(2.93f, 2.87f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 13.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(1.15f, 3.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(12f, 7.29f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(12.71f, 8f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(12f, 8.71f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.29f, 8f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _SpeakerMute16!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerMute16: ImageVector? = null
