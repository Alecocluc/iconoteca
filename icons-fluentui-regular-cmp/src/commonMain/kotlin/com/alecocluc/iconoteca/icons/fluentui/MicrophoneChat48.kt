package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicrophoneChat48: ImageVector
    get() {
        if (_MicrophoneChat48 != null) {
            return _MicrophoneChat48!!
        }
        _MicrophoneChat48 = ImageVector.Builder(
            name = "MicrophoneChat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.75f, 25.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                arcToRelative(12f, 12f, 0f, false, true, -10.75f, 11.94f)
                verticalLineToRelative(3.81f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-3.81f)
                arcTo(12f, 12f, 0f, false, true, 21f, 27f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 19f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(20f, 4f)
                curveToRelative(4.2f, 0f, 8.01f, 1.61f, 10.87f, 4.26f)
                curveToRelative(-0.93f, 0.22f, -1.8f, 0.59f, -2.6f, 1.08f)
                arcTo(13.5f, 13.5f, 0f, false, false, 8f, 26.2f)
                curveToRelative(0.14f, 0.27f, 0.18f, 0.58f, 0.1f, 0.88f)
                lineTo(6.5f, 33.5f)
                lineToRelative(6.42f, -1.6f)
                curveToRelative(0.3f, -0.08f, 0.61f, -0.04f, 0.88f, 0.1f)
                arcToRelative(13.43f, 13.43f, 0f, false, false, 6.8f, 1.49f)
                arcToRelative(14f, 14f, 0f, false, false, 1.56f, 2.36f)
                arcToRelative(16.14f, 16.14f, 0f, false, true, -9.08f, -1.42f)
                lineToRelative(-5.97f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.03f, -3.04f)
                lineToRelative(1.49f, -5.97f)
                arcTo(16f, 16f, 0f, false, true, 20f, 4f)
                close()
                moveToRelative(13f, 6f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                verticalLineToRelative(10f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                verticalLineTo(17f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineTo(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                close()
            }
        }.build()
        return _MicrophoneChat48!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat48: ImageVector? = null
