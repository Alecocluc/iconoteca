package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnRightLeft48: ImageVector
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
                moveTo(9.53f, 9.4f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.94f, -2.3f)
                lineToRelative(31.31f, 12.82f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.16f)
                lineToRelative(-30.2f, 12.38f)
                lineToRelative(8.71f, 4.16f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.08f, 2.26f)
                lineToRelative(-11.5f, -5.5f)
                curveToRelative(-0.6f, -0.29f, -0.87f, -1f, -0.61f, -1.61f)
                lineToRelative(5f, -12f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.3f, 0.96f)
                lineToRelative(-3.95f, 9.48f)
                lineTo(40.27f, 22f)
                lineTo(9.53f, 9.4f)
                close()
            }
        }.build()
        return _ArrowTurnRightLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightLeft48: ImageVector? = null
