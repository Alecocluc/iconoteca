package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerOff16: ImageVector
    get() {
        if (_SpeakerOff16 != null) {
            return _SpeakerOff16!!
        }
        _SpeakerOff16 = ImageVector.Builder(
            name = "SpeakerOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 9.7f)
                lineToRelative(5.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.29f, 5f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 5f, 2f, 5.66f, 2f, 6.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.72f)
                lineToRelative(2.93f, 2.87f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 13.5f)
                verticalLineTo(9.7f)
                close()
                moveToRelative(-1f, -1f)
                verticalLineToRelative(3.6f)
                lineToRelative(-2.22f, -2.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.79f)
                lineToRelative(2.7f, 2.72f)
                close()
                moveToRelative(0f, -2.82f)
                verticalLineToRelative(-2.2f)
                lineTo(6.89f, 4.78f)
                lineToRelative(-0.7f, -0.71f)
                lineToRelative(1.96f, -1.92f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 2.5f)
                verticalLineToRelative(4.38f)
                lineToRelative(-1f, -1f)
                close()
                moveToRelative(3.7f, 3.7f)
                lineToRelative(-0.79f, -0.79f)
                arcToRelative(3.43f, 3.43f, 0f, false, false, -0.33f, -2.42f)
                arcToRelative(2.38f, 2.38f, 0f, false, false, -0.4f, -0.48f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.62f, -0.78f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 0.19f, 0.18f)
                curveToRelative(0.1f, 0.12f, 0.26f, 0.3f, 0.4f, 0.54f)
                curveToRelative(0.3f, 0.48f, 0.57f, 1.2f, 0.57f, 2.15f)
                curveToRelative(0f, 0.63f, -0.12f, 1.16f, -0.3f, 1.59f)
                close()
                moveToRelative(1.53f, 1.52f)
                lineToRelative(-0.75f, -0.74f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.4f, -5.42f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, -0.88f, -1.04f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.62f, -0.8f)
                verticalLineToRelative(0.01f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.03f, 0.03f)
                arcToRelative(3.14f, 3.14f, 0f, false, true, 0.32f, 0.3f)
                arcTo(6.52f, 6.52f, 0f, false, true, 14f, 8f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.77f, 3.1f)
                close()
            }
        }.build()
        return _SpeakerOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerOff16: ImageVector? = null
