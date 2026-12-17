package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicrophoneChat16: ImageVector
    get() {
        if (_MicrophoneChat16 != null) {
            return _MicrophoneChat16!!
        }
        _MicrophoneChat16 = ImageVector.Builder(
            name = "MicrophoneChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4f, 4.47f)
                verticalLineToRelative(1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.53f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-9f, -7f)
                curveToRelative(1.36f, 0f, 2.6f, 0.5f, 3.56f, 1.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.88f, 0.58f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.65f, 5.74f)
                curveToRelative(0.06f, 0.1f, 0.08f, 0.24f, 0.05f, 0.36f)
                lineTo(2.1f, 10.9f)
                lineToRelative(1.92f, -0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.05f)
                curveTo(5f, 10.8f, 5.73f, 11f, 6.5f, 11f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.17f, 0.34f, 0.38f, 0.66f, 0.62f, 0.95f)
                arcToRelative(5.55f, 5.55f, 0f, false, true, -3.14f, -0.51f)
                lineToRelative(-2.15f, 0.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.91f)
                lineToRelative(0.53f, -2.16f)
                arcTo(5.5f, 5.5f, 0f, false, true, 6.5f, 1f)
                close()
                moveToRelative(5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 5.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 3f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _MicrophoneChat16!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat16: ImageVector? = null
