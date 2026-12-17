package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlugConnected20: ImageVector
    get() {
        if (_PlugConnected20 != null) {
            return _PlugConnected20!!
        }
        _PlugConnected20 = ImageVector.Builder(
            name = "PlugConnected20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(14.48f, 4.8f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -5.33f, 0.34f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.1f)
                lineToRelative(3.6f, 3.6f)
                curveToRelative(0.58f, 0.59f, 1.52f, 0.59f, 2.1f, 0f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 0.34f, -5.33f)
                lineToRelative(2.66f, -2.67f)
                close()
                moveToRelative(-4f, 7.6f)
                curveToRelative(-0.2f, 0.19f, -0.5f, 0.19f, -0.7f, 0f)
                lineToRelative(-3.6f, -3.6f)
                curveToRelative(-0.19f, -0.2f, -0.19f, -0.5f, 0f, -0.7f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(3.04f, 3.04f, 0f, false, true, 4.3f, 4.3f)
                lineToRelative(-0.3f, 0.3f)
                close()
                moveToRelative(-6.3f, -1.6f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -0.34f, 5.33f)
                lineToRelative(-2.66f, 2.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.67f, -2.66f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 5.33f, -0.34f)
                lineToRelative(0.3f, -0.3f)
                curveToRelative(0.59f, -0.58f, 0.59f, -1.52f, 0f, -2.1f)
                lineToRelative(-3.6f, -3.6f)
                close()
                moveToRelative(-1.4f, 0.7f)
                curveToRelative(0.2f, -0.19f, 0.5f, -0.19f, 0.7f, 0f)
                lineToRelative(3.6f, 3.6f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(3.04f, 3.04f, 0f, true, true, -4.3f, -4.3f)
                lineToRelative(0.3f, -0.3f)
                close()
            }
        }.build()
        return _PlugConnected20!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected20: ImageVector? = null
