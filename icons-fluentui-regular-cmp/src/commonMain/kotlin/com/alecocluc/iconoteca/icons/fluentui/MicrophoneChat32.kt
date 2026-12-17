package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicrophoneChat32: ImageVector
    get() {
        if (_MicrophoneChat32 != null) {
            return _MicrophoneChat32!!
        }
        _MicrophoneChat32 = ImageVector.Builder(
            name = "MicrophoneChat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(9f, 9f, 0f, false, true, -8f, 8.94f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2.06f)
                arcTo(9f, 9f, 0f, false, true, 13f, 18f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(13f, 2f)
                curveToRelative(2.78f, 0f, 5.32f, 1.03f, 7.26f, 2.74f)
                curveToRelative(-0.73f, 0.2f, -1.4f, 0.53f, -2.01f, 0.95f)
                arcTo(9f, 9f, 0f, false, false, 4.98f, 17.08f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 0.7f)
                lineTo(4f, 22f)
                lineToRelative(4.23f, -1.06f)
                lineToRelative(0.09f, -0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0.6f, 0.1f)
                curveToRelative(1.03f, 0.51f, 2.16f, 0.84f, 3.36f, 0.94f)
                curveToRelative(0.29f, 0.72f, 0.66f, 1.4f, 1.1f, 2.02f)
                lineTo(13f, 24f)
                curveToRelative(-1.66f, 0f, -3.23f, -0.37f, -4.64f, -1.03f)
                lineToRelative(-3.87f, 0.97f)
                arcToRelative(2f, 2f, 0f, false, true, -2.43f, -2.42f)
                lineToRelative(0.97f, -3.87f)
                arcTo(11f, 11f, 0f, false, true, 13f, 2f)
                close()
                moveToRelative(9f, 4f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(7f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _MicrophoneChat32!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat32: ImageVector? = null
