package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugConnected28: ImageVector
    get() {
        if (_PlugConnected28 != null) {
            return _PlugConnected28!!
        }
        _PlugConnected28 = ImageVector.Builder(
            name = "PlugConnected28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.31f, 5.8f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 3.88f)
                lineToRelative(6.01f, 6.01f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.89f, 0f)
                lineToRelative(0.74f, -0.74f)
                arcToRelative(7f, 7f, 0f, false, false, 0.5f, -9.34f)
                lineToRelative(2.33f, -2.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2.33f, 2.33f)
                arcToRelative(7f, 7f, 0f, false, false, -9.34f, 0.5f)
                lineToRelative(-0.74f, 0.74f)
                close()
                moveToRelative(3.38f, 12.52f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, 3.88f)
                lineToRelative(-0.74f, 0.75f)
                arcToRelative(7f, 7f, 0f, false, true, -9.34f, 0.5f)
                lineToRelative(-2.33f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.33f, -2.33f)
                arcToRelative(7f, 7f, 0f, false, true, 0.5f, -9.34f)
                lineToRelative(0.74f, -0.74f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.9f, 0f)
                lineToRelative(6f, 6f)
                close()
            }
        }.build()
        return _PlugConnected28!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected28: ImageVector? = null
