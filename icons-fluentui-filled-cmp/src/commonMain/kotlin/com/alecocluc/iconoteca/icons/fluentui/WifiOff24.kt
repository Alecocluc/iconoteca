package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WifiOff24: ImageVector
    get() {
        if (_WifiOff24 != null) {
            return _WifiOff24!!
        }
        _WifiOff24 = ImageVector.Builder(
            name = "WifiOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.86f, 14.27f)
                lineToRelative(7.43f, 7.44f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-18f, -18f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineToRelative(3.1f, 3.1f)
                arcToRelative(11.97f, 11.97f, 0f, false, false, -3.21f, 3.17f)
                arcToRelative(1f, 1f, 0f, false, false, 1.64f, 1.14f)
                arcToRelative(9.94f, 9.94f, 0f, false, true, 3.01f, -2.87f)
                lineTo(8f, 9.4f)
                arcToRelative(8.14f, 8.14f, 0f, false, false, -3.2f, 3.38f)
                arcToRelative(1f, 1f, 0f, false, false, 1.78f, 0.9f)
                arcToRelative(6.08f, 6.08f, 0f, false, true, 2.9f, -2.8f)
                lineToRelative(1.41f, 1.42f)
                arcToRelative(5.2f, 5.2f, 0f, false, false, -3.63f, 3.01f)
                arcToRelative(1f, 1f, 0f, false, false, 1.83f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, true, 3.78f, -1.84f)
                close()
                moveToRelative(-1.33f, -5.93f)
                lineToRelative(2.22f, 2.23f)
                arcToRelative(6.1f, 6.1f, 0f, false, true, 3.76f, 3.13f)
                arcToRelative(1f, 1f, 0f, true, false, 1.78f, -0.9f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, -7.76f, -4.45f)
                close()
                moveTo(8.5f, 5.33f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(9.9f, 9.9f, 0f, false, true, 10.02f, 4.15f)
                arcToRelative(1f, 1f, 0f, true, false, 1.64f, -1.14f)
                arcTo(11.91f, 11.91f, 0f, false, false, 8.51f, 5.33f)
                close()
                moveToRelative(4.55f, 11.11f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, 2.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -2.12f)
                close()
            }
        }.build()
        return _WifiOff24!!
    }

@Suppress("ObjectPropertyName")
private var _WifiOff24: ImageVector? = null
