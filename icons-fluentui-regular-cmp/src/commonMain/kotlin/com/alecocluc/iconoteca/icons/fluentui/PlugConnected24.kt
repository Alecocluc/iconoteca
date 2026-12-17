package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlugConnected24: ImageVector
    get() {
        if (_PlugConnected24 != null) {
            return _PlugConnected24!!
        }
        _PlugConnected24 = ImageVector.Builder(
            name = "PlugConnected24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.49f, 5.57f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -1.9f, 8.96f)
                curveToRelative(-0.64f, 0.35f, -1.42f, 0.14f, -1.94f, -0.38f)
                lineToRelative(-5.8f, -5.8f)
                curveToRelative(-0.52f, -0.52f, -0.73f, -1.3f, -0.38f, -1.95f)
                arcToRelative(6f, 6f, 0f, false, true, 8.96f, -1.89f)
                lineToRelative(2.29f, -2.29f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.29f, 2.3f)
                close()
                moveToRelative(-2.02f, 7.26f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -6.3f, -6.3f)
                curveToRelative(-0.27f, 0.35f, -0.19f, 0.83f, 0.12f, 1.14f)
                lineToRelative(5.04f, 5.04f)
                curveToRelative(0.31f, 0.3f, 0.8f, 0.39f, 1.14f, 0.12f)
                close()
                moveTo(3.28f, 21.78f)
                lineToRelative(2.3f, -2.29f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 8.95f, -1.9f)
                curveToRelative(0.35f, -0.64f, 0.14f, -1.42f, -0.38f, -1.94f)
                lineToRelative(-5.8f, -5.8f)
                curveToRelative(-0.52f, -0.52f, -1.3f, -0.73f, -1.95f, -0.38f)
                arcToRelative(6f, 6f, 0f, false, false, -1.89f, 8.96f)
                lineToRelative(-2.29f, 2.29f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                close()
                moveToRelative(4.39f, -10.49f)
                lineToRelative(5.04f, 5.04f)
                curveToRelative(0.3f, 0.31f, 0.39f, 0.8f, 0.12f, 1.14f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -6.3f, -6.3f)
                curveToRelative(0.35f, -0.27f, 0.83f, -0.19f, 1.14f, 0.12f)
                close()
            }
        }.build()
        return _PlugConnected24!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected24: ImageVector? = null
