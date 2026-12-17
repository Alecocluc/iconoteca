package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnRightLeft48: ImageVector
    get() {
        if (_ArrowTurnRightLeft48 != null) {
            return _ArrowTurnRightLeft48!!
        }
        _ArrowTurnRightLeft48 = ImageVector.Builder(
            name = "ArrowTurnRightLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.94f, 9.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.12f, -2.8f)
                lineTo(41.6f, 19.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.04f, 4.63f)
                lineTo(12.4f, 36.63f)
                lineToRelative(7.73f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.24f, 2.74f)
                lineToRelative(-11f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.76f, -1.95f)
                lineToRelative(5f, -12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.77f, 1.16f)
                lineToRelative(-3.66f, 8.78f)
                lineToRelative(28.13f, -11.82f)
                lineTo(8.94f, 9.89f)
                close()
            }
        }.build()
        return _ArrowTurnRightLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightLeft48: ImageVector? = null
