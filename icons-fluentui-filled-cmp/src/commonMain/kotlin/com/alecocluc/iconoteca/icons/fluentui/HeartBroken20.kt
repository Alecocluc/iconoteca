package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartBroken20: ImageVector
    get() {
        if (_HeartBroken20 != null) {
            return _HeartBroken20!!
        }
        _HeartBroken20 = ImageVector.Builder(
            name = "HeartBroken20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.27f, 4.18f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6f, 0.1f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, 0f, 6.18f)
                lineToRelative(6.28f, 6.34f)
                curveToRelative(0.26f, 0.27f, 0.69f, 0.27f, 0.95f, 0f)
                lineToRelative(6.24f, -6.3f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -0.02f, -6.19f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6.13f, -0.01f)
                lineToRelative(-0.59f, 0.59f)
                lineToRelative(-1.34f, 2.06f)
                lineToRelative(3f, 2.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.03f, 0.73f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.71f, -0.7f)
                lineToRelative(1.62f, -1.62f)
                lineToRelative(-2.92f, -2.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.66f)
                lineToRelative(1.7f, -2.6f)
                close()
            }
        }.build()
        return _HeartBroken20!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken20: ImageVector? = null
