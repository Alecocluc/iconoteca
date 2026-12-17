package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartBroken24: ImageVector
    get() {
        if (_HeartBroken24 != null) {
            return _HeartBroken24!!
        }
        _HeartBroken24 = ImageVector.Builder(
            name = "HeartBroken24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.28f, 5.03f)
                lineToRelative(-0.1f, -0.1f)
                arcToRelative(5.37f, 5.37f, 0f, true, false, -7.6f, 7.6f)
                lineToRelative(7.89f, 7.9f)
                curveToRelative(0.3f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(7.9f, -7.9f)
                arcToRelative(5.38f, 5.38f, 0f, true, false, -7.61f, -7.6f)
                lineToRelative(-0.79f, 0.8f)
                lineToRelative(-1.88f, 3.02f)
                lineToRelative(3.68f, 3.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.02f, 0.73f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2.12f, -2.12f)
                lineToRelative(-3.6f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.64f)
                lineToRelative(2.21f, -3.56f)
                close()
            }
        }.build()
        return _HeartBroken24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken24: ImageVector? = null
