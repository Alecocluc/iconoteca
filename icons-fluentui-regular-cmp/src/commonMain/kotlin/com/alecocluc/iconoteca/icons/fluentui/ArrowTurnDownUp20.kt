package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnDownUp20: ImageVector
    get() {
        if (_ArrowTurnDownUp20 != null) {
            return _ArrowTurnDownUp20!!
        }
        _ArrowTurnDownUp20 = ImageVector.Builder(
            name = "ArrowTurnDownUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.57f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.31f)
                lineToRelative(2f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.93f, 0.38f)
                lineTo(15.5f, 4.85f)
                lineToRelative(-4.59f, 11.52f)
                arcToRelative(1f, 1f, 0f, false, true, -1.85f, 0.03f)
                lineTo(4.04f, 4.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, -0.4f)
                lineTo(9.98f, 16f)
                lineToRelative(4.57f, -11.47f)
                lineToRelative(-3.83f, 1.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, -0.9f)
                lineToRelative(4.98f, -2.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.3f, -0.06f)
                close()
            }
        }.build()
        return _ArrowTurnDownUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownUp20: ImageVector? = null
