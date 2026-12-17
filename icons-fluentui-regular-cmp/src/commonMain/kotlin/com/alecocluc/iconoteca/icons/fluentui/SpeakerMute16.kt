package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerMute16: ImageVector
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
                moveTo(8.7f, 2.04f)
                curveToRelative(0.18f, 0.08f, 0.3f, 0.26f, 0.3f, 0.46f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, 0.36f)
                lineToRelative(-2.93f, -2.88f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.48f)
                verticalLineTo(6.5f)
                curveTo(2f, 5.66f, 2.67f, 5f, 3.5f, 5f)
                horizontalLineToRelative(1.72f)
                lineToRelative(2.93f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.1f)
                close()
                moveTo(8f, 3.69f)
                lineTo(5.78f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.13f)
                lineTo(8f, 12.31f)
                verticalLineTo(3.69f)
                close()
                moveToRelative(2.15f, 2.46f)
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
