package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartBroken16: ImageVector
    get() {
        if (_HeartBroken16 != null) {
            return _HeartBroken16!!
        }
        _HeartBroken16 = ImageVector.Builder(
            name = "HeartBroken16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.35f, 3.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.4f, 4.76f)
                lineToRelative(4.72f, 4.7f)
                curveToRelative(0.19f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4.69f, -4.67f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.61f, -4.6f)
                lineToRelative(-0.04f, 0.02f)
                lineTo(7.16f, 5.9f)
                lineToRelative(2.16f, 1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.03f, 0.73f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.11f, -1.12f)
                lineToRelative(-2.08f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.65f)
                lineToRelative(1.27f, -1.96f)
                close()
            }
        }.build()
        return _HeartBroken16!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken16: ImageVector? = null
