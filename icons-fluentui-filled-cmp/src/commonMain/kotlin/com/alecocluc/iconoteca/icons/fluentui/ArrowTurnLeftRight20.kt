package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnLeftRight20: ImageVector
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
                moveTo(15.53f, 15.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.4f, -1.03f)
                lineToRelative(-2.5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.35f, 0.67f)
                lineToRelative(1.62f, 3.24f)
                lineTo(3.88f, 9f)
                lineToRelative(10.67f, -4.57f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.6f, -1.38f)
                lineTo(2.77f, 7.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.29f)
                lineToRelative(10.46f, 4.6f)
                lineToRelative(-3.25f, 1.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.56f, 1.4f)
                lineToRelative(5f, -2f)
                close()
            }
        }.build()
        return _ArrowTurnLeftRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftRight20: ImageVector? = null
