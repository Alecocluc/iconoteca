package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlugConnected32: ImageVector
    get() {
        if (_PlugConnected32 != null) {
            return _PlugConnected32!!
        }
        _PlugConnected32 = ImageVector.Builder(
            name = "PlugConnected32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.45f, 6.53f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(7.43f, 7.42f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineToRelative(0.03f, -0.04f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0.67f, -11.27f)
                lineTo(29.7f, 3.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineToRelative(-3.53f, 3.53f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -11.27f, 0.67f)
                lineToRelative(-0.04f, 0.04f)
                close()
                moveToRelative(1.42f, 3.18f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.77f)
                lineToRelative(0.04f, -0.04f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 9.19f, 9.2f)
                lineToRelative(-0.04f, 0.03f)
                curveToRelative(-0.49f, 0.49f, -1.28f, 0.49f, -1.77f, 0f)
                lineToRelative(-7.42f, -7.42f)
                close()
                moveToRelative(3.68f, 15.76f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -4.6f)
                lineToRelative(-7.43f, -7.42f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.6f, 0f)
                lineToRelative(-0.03f, 0.04f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -0.66f, 11.27f)
                lineTo(2.3f, 28.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, 1.42f)
                lineToRelative(3.53f, -3.53f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 11.27f, -0.67f)
                lineToRelative(0.04f, -0.04f)
                close()
                moveToRelative(-1.41f, -3.18f)
                curveToRelative(0.48f, 0.49f, 0.48f, 1.28f, 0f, 1.77f)
                lineToRelative(-0.04f, 0.04f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.2f, -9.2f)
                lineToRelative(0.04f, -0.03f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                lineToRelative(7.43f, 7.42f)
                close()
            }
        }.build()
        return _PlugConnected32!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected32: ImageVector? = null
