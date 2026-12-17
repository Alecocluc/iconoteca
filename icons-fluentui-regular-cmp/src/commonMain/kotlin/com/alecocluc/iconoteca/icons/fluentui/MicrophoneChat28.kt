package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicrophoneChat28: ImageVector
    get() {
        if (_MicrophoneChat28 != null) {
            return _MicrophoneChat28!!
        }
        _MicrophoneChat28 = ImageVector.Builder(
            name = "MicrophoneChat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.75f, 15.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                arcToRelative(7f, 7f, 0f, false, true, -6.25f, 6.96f)
                verticalLineToRelative(2.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.3f)
                arcTo(7f, 7f, 0f, false, true, 12.5f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(11.5f, 2f)
                curveToRelative(2.78f, 0f, 5.28f, 1.2f, 7.02f, 3.1f)
                curveToRelative(-0.55f, 0.1f, -1.07f, 0.3f, -1.54f, 0.58f)
                arcToRelative(8f, 8f, 0f, false, false, -12.55f, 9.57f)
                curveToRelative(0.1f, 0.16f, 0.11f, 0.35f, 0.07f, 0.53f)
                lineToRelative(-0.9f, 3.63f)
                lineToRelative(3.62f, -0.9f)
                lineToRelative(0.13f, -0.03f)
                curveToRelative(0.14f, 0f, 0.28f, 0.02f, 0.4f, 0.09f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, 4.54f, 0.9f)
                arcToRelative(8f, 8f, 0f, false, false, 0.85f, 1.38f)
                arcToRelative(9.56f, 9.56f, 0f, false, true, -5.83f, -0.83f)
                lineToRelative(-3.76f, 0.94f)
                curveToRelative(-0.91f, 0.23f, -1.74f, -0.6f, -1.51f, -1.51f)
                lineToRelative(0.94f, -3.76f)
                arcTo(9.5f, 9.5f, 0f, false, true, 11.5f, 2f)
                close()
                moveToRelative(8f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
                moveToRelative(0f, 1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17f, 10f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                close()
            }
        }.build()
        return _MicrophoneChat28!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat28: ImageVector? = null
