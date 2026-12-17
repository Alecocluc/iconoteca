package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugConnected20: ImageVector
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
                moveTo(17.78f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-2.45f, 2.45f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -5.12f, 0.48f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.1f)
                lineToRelative(3.6f, 3.6f)
                curveToRelative(0.58f, 0.59f, 1.52f, 0.59f, 2.1f, 0f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 0.48f, -5.12f)
                lineToRelative(2.45f, -2.45f)
                close()
                moveTo(7.55f, 8.85f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -0.48f, 5.12f)
                lineToRelative(-2.45f, 2.45f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.45f, -2.45f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, 5.12f, -0.48f)
                lineToRelative(0.3f, -0.3f)
                curveToRelative(0.59f, -0.58f, 0.59f, -1.52f, 0f, -2.1f)
                lineToRelative(-3.6f, -3.6f)
                close()
            }
        }.build()
        return _PlugConnected20!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected20: ImageVector? = null
