package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartBroken20: ImageVector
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
                moveToRelative(16.74f, 10.5f)
                lineToRelative(-6.24f, 6.3f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.95f, 0f)
                lineToRelative(-6.27f, -6.34f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, -0.02f, -6.19f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 6.13f, 0.02f)
                lineToRelative(0.6f, 0.61f)
                lineToRelative(0.06f, -0.06f)
                lineToRelative(0.54f, -0.54f)
                lineToRelative(0.1f, -0.1f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 6.03f, 0.11f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 0.02f, 6.19f)
                close()
                moveToRelative(-5.76f, -5.18f)
                lineToRelative(-0.03f, 0.03f)
                lineToRelative(-0.2f, 0.2f)
                lineToRelative(-0.4f, 0.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.04f)
                lineToRelative(-1f, 1f)
                lineToRelative(2.32f, 2.31f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.52f, 0f, 0.71f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.64f, -1.65f)
                lineToRelative(-2.31f, -2.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(9.29f, 5.6f)
                lineToRelative(-0.61f, -0.62f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, -4.7f, -0.01f)
                arcToRelative(3.4f, 3.4f, 0f, false, false, 0f, 4.78f)
                lineToRelative(6.05f, 6.1f)
                lineToRelative(6f, -6.06f)
                arcTo(3.4f, 3.4f, 0f, false, false, 16f, 5.02f)
                arcTo(3.3f, 3.3f, 0f, false, false, 11.3f, 5f)
                lineToRelative(-0.32f, 0.32f)
                close()
            }
        }.build()
        return _HeartBroken20!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken20: ImageVector? = null
