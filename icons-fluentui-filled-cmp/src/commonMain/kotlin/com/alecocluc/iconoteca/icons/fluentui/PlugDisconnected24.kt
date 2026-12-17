package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugDisconnected24: ImageVector
    get() {
        if (_PlugDisconnected24 != null) {
            return _PlugDisconnected24!!
        }
        _PlugDisconnected24 = ImageVector.Builder(
            name = "PlugDisconnected24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7f, 3.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-1.8f, 1.79f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -5.26f, 0.6f)
                lineToRelative(-1.06f, 1.07f)
                curveToRelative(-0.69f, 0.69f, -0.69f, 1.8f, 0f, 2.48f)
                lineToRelative(3.58f, 3.58f)
                curveToRelative(0.69f, 0.69f, 1.8f, 0.69f, 2.48f, 0f)
                lineToRelative(1.07f, -1.06f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0.6f, -5.26f)
                lineToRelative(1.8f, -1.8f)
                close()
                moveToRelative(-11f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-1.48f, 1.46f)
                lineToRelative(-0.29f, -0.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-1.78f, 1.77f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -0.6f, 5.26f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(1.8f, -1.79f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 5.25f, -0.6f)
                lineToRelative(1.77f, -1.78f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-0.3f, -0.3f)
                lineToRelative(1.48f, -1.46f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineToRelative(-1.47f, 1.47f)
                lineToRelative(-1.58f, -1.58f)
                lineToRelative(1.47f, -1.47f)
                close()
            }
        }.build()
        return _PlugDisconnected24!!
    }

@Suppress("ObjectPropertyName")
private var _PlugDisconnected24: ImageVector? = null
