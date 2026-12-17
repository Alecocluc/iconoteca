package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicrophoneChat24: ImageVector
    get() {
        if (_MicrophoneChat24 != null) {
            return _MicrophoneChat24!!
        }
        _MicrophoneChat24 = ImageVector.Builder(
            name = "MicrophoneChat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.75f, 12.75f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                arcToRelative(6f, 6f, 0f, false, true, -5.25f, 5.95f)
                verticalLineToRelative(1.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.8f)
                arcToRelative(6f, 6f, 0f, false, true, -5.25f, -5.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(10f, 2f)
                curveToRelative(2.1f, 0f, 4f, 0.8f, 5.43f, 2.13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 8.5f)
                verticalLineToRelative(3.42f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, -2.5f, 1.58f)
                curveToRelative(0f, 1.68f, 0.6f, 3.22f, 1.58f, 4.43f)
                arcToRelative(8.09f, 8.09f, 0f, false, true, -4.53f, -0.72f)
                lineToRelative(-3f, 0.75f)
                curveToRelative(-0.91f, 0.23f, -1.74f, -0.6f, -1.51f, -1.51f)
                lineToRelative(0.75f, -3f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(6.5f, 3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 20f, 8.5f)
                verticalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                verticalLineToRelative(-5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 16.5f, 5f)
                close()
            }
        }.build()
        return _MicrophoneChat24!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat24: ImageVector? = null
