package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnDownUp20: ImageVector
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
                moveTo(16.45f, 3.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, -0.4f)
                lineToRelative(-5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.67f, 1.35f)
                lineToRelative(3.24f, -1.62f)
                lineTo(10f, 15.12f)
                lineTo(5.44f, 4.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.38f, 0.6f)
                lineToRelative(4.8f, 11.19f)
                curveToRelative(0.43f, 1f, 1.85f, 1f, 2.29f, 0f)
                lineToRelative(4.6f, -10.46f)
                lineToRelative(1.3f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, -0.56f)
                lineToRelative(-2f, -5f)
                close()
            }
        }.build()
        return _ArrowTurnDownUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownUp20: ImageVector? = null
