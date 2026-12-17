package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicrophoneChat28: ImageVector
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
                arcTo(5f, 5f, 0f, false, false, 14.5f, 10f)
                verticalLineToRelative(4.78f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, -3f, 1.22f)
                curveToRelative(0f, 1.83f, 0.61f, 3.5f, 1.64f, 4.86f)
                arcToRelative(9.56f, 9.56f, 0f, false, true, -5.83f, -0.84f)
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
            }
        }.build()
        return _MicrophoneChat28!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat28: ImageVector? = null
