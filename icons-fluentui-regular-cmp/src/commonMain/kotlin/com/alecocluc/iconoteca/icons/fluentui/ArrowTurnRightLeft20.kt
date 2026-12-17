package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnRightLeft20: ImageVector
    get() {
        if (_ArrowTurnRightLeft20 != null) {
            return _ArrowTurnRightLeft20!!
        }
        _ArrowTurnRightLeft20 = ImageVector.Builder(
            name = "ArrowTurnRightLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.31f, 0.4f)
                lineToRelative(5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.38f, -0.93f)
                lineTo(5.85f, 14.5f)
                lineToRelative(11.52f, -4.59f)
                arcToRelative(1f, 1f, 0f, false, false, 0.03f, -1.85f)
                lineTo(5.7f, 3.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineTo(17f, 8.98f)
                lineTo(5.53f, 13.55f)
                lineToRelative(1.92f, -3.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.9f, -0.44f)
                lineToRelative(-2.49f, 4.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, 0.3f)
                close()
            }
        }.build()
        return _ArrowTurnRightLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightLeft20: ImageVector? = null
