package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnLeftRight48: ImageVector
    get() {
        if (_ArrowTurnLeftRight48 != null) {
            return _ArrowTurnLeftRight48!!
        }
        _ArrowTurnLeftRight48 = ImageVector.Builder(
            name = "ArrowTurnLeftRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.06f, 9.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.12f, -2.8f)
                lineTo(7.4f, 19.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.04f, 4.63f)
                lineToRelative(29.26f, 12.3f)
                lineToRelative(-7.73f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.24f, 2.74f)
                lineToRelative(11f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.77f, -1.95f)
                lineToRelative(-5f, -12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.77f, 1.16f)
                lineToRelative(3.65f, 8.78f)
                lineTo(9.64f, 22.04f)
                lineTo(40.06f, 9.89f)
                close()
            }
        }.build()
        return _ArrowTurnLeftRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftRight48: ImageVector? = null
