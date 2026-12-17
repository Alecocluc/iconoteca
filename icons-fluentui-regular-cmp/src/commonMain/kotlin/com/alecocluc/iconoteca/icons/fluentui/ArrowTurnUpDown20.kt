package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnUpDown20: ImageVector
    get() {
        if (_ArrowTurnUpDown20 != null) {
            return _ArrowTurnUpDown20!!
        }
        _ArrowTurnUpDown20 = ImageVector.Builder(
            name = "ArrowTurnUpDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.57f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.31f)
                lineToRelative(2f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.93f, -0.38f)
                lineToRelative(-1.54f, 3.84f)
                lineToRelative(-4.59f, -11.52f)
                arcToRelative(1f, 1f, 0f, false, false, -1.85f, -0.03f)
                lineTo(4.04f, 15.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, 0.4f)
                lineTo(9.98f, 4f)
                lineToRelative(4.57f, 11.47f)
                lineToRelative(-3.83f, -1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.9f)
                lineToRelative(4.98f, 2.49f)
                curveToRelative(0.1f, 0.05f, 0.2f, 0.07f, 0.3f, 0.06f)
                close()
            }
        }.build()
        return _ArrowTurnUpDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnUpDown20: ImageVector? = null
