package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnLeftRight20: ImageVector
    get() {
        if (_ArrowTurnLeftRight20 != null) {
            return _ArrowTurnLeftRight20!!
        }
        _ArrowTurnLeftRight20 = ImageVector.Builder(
            name = "ArrowTurnLeftRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 14.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, 0.4f)
                lineToRelative(-5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.93f)
                lineToRelative(3.84f, -1.54f)
                lineTo(2.63f, 9.91f)
                arcToRelative(1f, 1f, 0f, false, true, -0.03f, -1.85f)
                lineToRelative(11.7f, -5.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.92f)
                lineTo(3f, 8.98f)
                lineToRelative(11.47f, 4.57f)
                lineToRelative(-1.92f, -3.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, -0.44f)
                lineToRelative(2.49f, 4.98f)
                curveToRelative(0.05f, 0.1f, 0.07f, 0.2f, 0.06f, 0.3f)
                close()
            }
        }.build()
        return _ArrowTurnLeftRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftRight20: ImageVector? = null
