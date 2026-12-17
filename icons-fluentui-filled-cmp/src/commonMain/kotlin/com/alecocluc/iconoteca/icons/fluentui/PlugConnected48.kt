package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugConnected48: ImageVector
    get() {
        if (_PlugConnected48 != null) {
            return _PlugConnected48!!
        }
        _PlugConnected48 = ImageVector.Builder(
            name = "PlugConnected48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.51f, 9.51f)
                lineToRelative(-1.27f, 1.27f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, 6.01f)
                lineTo(31.2f, 27.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 6.02f, 0f)
                lineToRelative(1.27f, -1.27f)
                arcToRelative(12f, 12f, 0f, false, false, 0.83f, -16.04f)
                lineToRelative(4.31f, -4.3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, -1.77f)
                lineToRelative(-4.31f, 4.3f)
                arcToRelative(12f, 12f, 0f, false, false, -16.05f, 0.84f)
                close()
                moveToRelative(6.25f, 27.7f)
                lineToRelative(-1.27f, 1.28f)
                arcToRelative(12f, 12f, 0f, false, true, -16.05f, 0.83f)
                lineToRelative(-4.3f, 4.31f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.77f, -1.76f)
                lineToRelative(4.3f, -4.31f)
                arcToRelative(12f, 12f, 0f, false, true, 0.84f, -16.05f)
                lineToRelative(1.27f, -1.27f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 6.02f, 0f)
                lineTo(27.76f, 31.2f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, 6.02f)
                close()
            }
        }.build()
        return _PlugConnected48!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected48: ImageVector? = null
