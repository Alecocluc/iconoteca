package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulseOff16: ImageVector
    get() {
        if (_MicPulseOff16 != null) {
            return _MicPulseOff16!!
        }
        _MicPulseOff16 = ImageVector.Builder(
            name = "MicPulseOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.3f, 14.02f)
                lineToRelative(0.85f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4f, 4.71f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.83f, 0.4f, 1.56f, 1.02f, 2.02f)
                curveToRelative(0.04f, -0.41f, 0.12f, -0.8f, 0.24f, -1.18f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 8f)
                verticalLineTo(5.7f)
                lineToRelative(1.98f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.32f, 6.32f)
                close()
                moveToRelative(-2.19f, -2.2f)
                lineToRelative(-0.15f, 0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.02f)
                lineToRelative(-0.64f, -1.8f)
                lineToRelative(-0.22f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.3f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.38f)
                lineToRelative(0.33f, -0.76f)
                lineToRelative(2.4f, 2.4f)
                close()
                moveTo(8.56f, 6.44f)
                lineToRelative(6f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6f, -6f)
                close()
                moveTo(4.79f, 2.67f)
                lineToRelative(0.71f, 0.71f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                verticalLineToRelative(1.1f)
                curveToRelative(0.32f, -0.16f, 0.65f, -0.3f, 1f, -0.4f)
                verticalLineToRelative(-0.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.2f, -1.83f)
                close()
                moveToRelative(0.53f, 9.67f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.28f, -1.16f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.32f, 4.34f)
                close()
            }
        }.build()
        return _MicPulseOff16!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulseOff16: ImageVector? = null
