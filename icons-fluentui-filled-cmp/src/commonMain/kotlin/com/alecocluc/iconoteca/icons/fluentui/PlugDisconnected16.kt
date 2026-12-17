package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugDisconnected16: ImageVector
    get() {
        if (_PlugDisconnected16 != null) {
            return _PlugDisconnected16!!
        }
        _PlugDisconnected16 = ImageVector.Builder(
            name = "PlugDisconnected16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.35f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.07f, 2.07f)
                arcToRelative(3.61f, 3.61f, 0f, false, false, -4.64f, 0.42f)
                lineToRelative(-0.13f, 0.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(3.18f, 3.19f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, 1.77f, 0f)
                lineToRelative(0.22f, -0.22f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, 0.31f, -4.6f)
                lineToRelative(2.06f, -2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-7.2f, 8.5f)
                lineToRelative(-0.88f, 0.88f)
                lineToRelative(-1.3f, -1.3f)
                lineToRelative(0.88f, -0.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-0.88f, 0.88f)
                lineTo(5f, 7.77f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineTo(3.03f, 8f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, -0.32f, 4.6f)
                lineTo(0.65f, 14.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.71f)
                lineToRelative(2.08f, -2.07f)
                curveToRelative(0.6f, 0.44f, 1.3f, 0.65f, 2.03f, 0.65f)
                curveToRelative(0.94f, 0f, 1.89f, -0.36f, 2.6f, -1.08f)
                lineToRelative(0.14f, -0.13f)
                curveToRelative(0.48f, -0.48f, 0.48f, -1.28f, 0f, -1.77f)
                lineToRelative(-0.23f, -0.22f)
                lineToRelative(0.88f, -0.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                close()
            }
        }.build()
        return _PlugDisconnected16!!
    }

@Suppress("ObjectPropertyName")
private var _PlugDisconnected16: ImageVector? = null
