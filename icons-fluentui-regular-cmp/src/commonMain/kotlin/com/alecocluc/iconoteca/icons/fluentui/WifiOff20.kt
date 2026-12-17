package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WifiOff20: ImageVector
    get() {
        if (_WifiOff20 != null) {
            return _WifiOff20!!
        }
        _WifiOff20 = ImageVector.Builder(
            name = "WifiOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.03f, 3.03f)
                arcToRelative(9.63f, 9.63f, 0f, false, false, -3.06f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, 0.57f)
                arcToRelative(8.61f, 8.61f, 0f, false, true, 2.97f, -2.7f)
                lineToRelative(1.44f, 1.44f)
                arcTo(6.44f, 6.44f, 0f, false, false, 4.28f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, 0.45f)
                arcTo(5.41f, 5.41f, 0f, false, true, 8.1f, 8.82f)
                lineToRelative(1.86f, 1.85f)
                arcToRelative(4.02f, 4.02f, 0f, false, false, -3.63f, 2.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, 0.4f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, 3.93f, -1.6f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.2f, 0.2f)
                lineToRelative(4.1f, 4.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(9.6f, 7.48f)
                lineToRelative(1.02f, 1.02f)
                arcToRelative(5.43f, 5.43f, 0f, false, true, 4.28f, 2.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, -0.46f)
                arcTo(6.43f, 6.43f, 0f, false, false, 9.6f, 7.48f)
                close()
                moveTo(7.14f, 5.01f)
                lineToRelative(0.8f, 0.81f)
                arcToRelative(8.6f, 8.6f, 0f, false, true, 9.2f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.83f, -0.57f)
                arcTo(9.61f, 9.61f, 0f, false, false, 7.14f, 5.02f)
                close()
                moveToRelative(3.82f, 8.78f)
                arcToRelative(1.3f, 1.3f, 0f, true, true, -1.83f, 1.83f)
                arcToRelative(1.3f, 1.3f, 0f, false, true, 1.83f, -1.83f)
                close()
            }
        }.build()
        return _WifiOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WifiOff20: ImageVector? = null
