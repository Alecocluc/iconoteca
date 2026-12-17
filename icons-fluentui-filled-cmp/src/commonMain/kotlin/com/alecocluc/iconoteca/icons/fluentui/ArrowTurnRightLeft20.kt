package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnRightLeft20: ImageVector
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
                moveTo(4.47f, 15.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.4f, -1.03f)
                lineToRelative(2.5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.35f, 0.67f)
                lineTo(6.3f, 13.33f)
                lineTo(16.12f, 9f)
                lineTo(5.45f, 4.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.6f, -1.38f)
                lineToRelative(11.19f, 4.8f)
                curveToRelative(1f, 0.43f, 1f, 1.85f, 0f, 2.29f)
                lineToRelative(-10.46f, 4.6f)
                lineToRelative(3.25f, 1.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.56f, 1.4f)
                lineToRelative(-5f, -2f)
                close()
            }
        }.build()
        return _ArrowTurnRightLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnRightLeft20: ImageVector? = null
