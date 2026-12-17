package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlugConnected16: ImageVector
    get() {
        if (_PlugConnected16 != null) {
            return _PlugConnected16!!
        }
        _PlugConnected16 = ImageVector.Builder(
            name = "PlugConnected16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.01f, 6.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineTo(4.03f, 7f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, -0.32f, 4.58f)
                lineToRelative(-2.06f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.08f, -2.07f)
                curveToRelative(0.6f, 0.44f, 1.3f, 0.66f, 2.03f, 0.66f)
                curveToRelative(0.94f, 0f, 1.89f, -0.37f, 2.6f, -1.08f)
                lineToRelative(0.14f, -0.14f)
                curveToRelative(0.48f, -0.48f, 0.48f, -1.28f, 0f, -1.76f)
                lineTo(6f, 6.77f)
                close()
                moveToRelative(8.34f, -5.13f)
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
            }
        }.build()
        return _PlugConnected16!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnected16: ImageVector? = null
