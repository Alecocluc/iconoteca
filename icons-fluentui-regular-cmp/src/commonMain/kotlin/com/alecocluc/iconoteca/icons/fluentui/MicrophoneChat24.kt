package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicrophoneChat24: ImageVector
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
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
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
                curveToRelative(-0.55f, 0.13f, -1.06f, 0.37f, -1.51f, 0.68f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.67f, 8.2f)
                curveToRelative(0.08f, 0.17f, 0.1f, 0.36f, 0.06f, 0.54f)
                lineToRelative(-0.72f, 2.86f)
                lineToRelative(2.86f, -0.72f)
                lineToRelative(0.14f, -0.02f)
                curveToRelative(0.13f, 0f, 0.27f, 0.02f, 0.4f, 0.09f)
                curveToRelative(0.9f, 0.47f, 1.92f, 0.74f, 3.01f, 0.74f)
                horizontalLineToRelative(0.17f)
                arcToRelative(7f, 7f, 0f, false, false, 0.9f, 1.43f)
                arcToRelative(8.07f, 8.07f, 0f, false, true, -4.52f, -0.72f)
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
                moveToRelative(0f, 1.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _MicrophoneChat24!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat24: ImageVector? = null
