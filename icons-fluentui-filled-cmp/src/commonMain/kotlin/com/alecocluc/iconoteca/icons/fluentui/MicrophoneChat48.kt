package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicrophoneChat48: ImageVector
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
                arcTo(9f, 9f, 0f, false, false, 24f, 17f)
                verticalLineToRelative(7.26f)
                arcTo(3.25f, 3.25f, 0f, false, false, 19f, 27f)
                curveToRelative(0f, 3.36f, 1.19f, 6.44f, 3.16f, 8.85f)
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
            }
        }.build()
        return _MicrophoneChat48!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneChat48: ImageVector? = null
