package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnUpDown48: ImageVector
    get() {
        if (_ArrowTurnUpDown48 != null) {
            return _ArrowTurnUpDown48!!
        }
        _ArrowTurnUpDown48 = ImageVector.Builder(
            name = "ArrowTurnUpDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.9f, 39.06f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.8f, -1.12f)
                lineTo(20.7f, 6.4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.63f, -0.04f)
                lineToRelative(12.3f, 29.26f)
                lineToRelative(3.5f, -7.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.74f, 1.24f)
                lineToRelative(-5f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.95f, 0.77f)
                lineToRelative(-12f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.16f, -2.77f)
                lineToRelative(8.78f, 3.65f)
                lineTo(23.04f, 8.64f)
                lineTo(10.89f, 39.06f)
                close()
            }
        }.build()
        return _ArrowTurnUpDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnUpDown48: ImageVector? = null
