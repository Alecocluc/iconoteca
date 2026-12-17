package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicrophoneChat20: ImageVector
    get() {
        if (_MicrophoneChat20 != null) {
            return _MicrophoneChat20!!
        }
        _MicrophoneChat20 = ImageVector.Builder(
            name = "MicrophoneChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 10.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(5f, 5f, 0f, false, true, -4.5f, 4.97f)
                verticalLineToRelative(1.53f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-1.53f)
                arcTo(5f, 5f, 0f, false, true, 9f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(8.5f, 2f)
                curveToRelative(1.48f, 0f, 2.84f, 0.5f, 3.93f, 1.32f)
                arcToRelative(4f, 4f, 0f, false, false, -0.94f, 0.56f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.88f, 7.14f)
                curveToRelative(0.06f, 0.11f, 0.07f, 0.24f, 0.04f, 0.35f)
                lineTo(3f, 14f)
                lineToRelative(2.62f, -0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.04f)
                arcTo(5.47f, 5.47f, 0f, false, false, 8.8f, 14f)
                arcToRelative(6f, 6f, 0f, false, false, 0.67f, 0.94f)
                arcToRelative(6.54f, 6.54f, 0f, false, true, -3.78f, -0.58f)
                lineToRelative(-2.45f, 0.62f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, -1.22f)
                lineToRelative(0.6f, -2.44f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8.5f, 2f)
                close()
                moveTo(14f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _MicrophoneChat20!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat20: ImageVector? = null
