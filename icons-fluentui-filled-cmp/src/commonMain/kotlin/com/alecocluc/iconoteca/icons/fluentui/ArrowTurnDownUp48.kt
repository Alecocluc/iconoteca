package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTurnDownUp48: ImageVector
    get() {
        if (_ArrowTurnDownUp48 != null) {
            return _ArrowTurnDownUp48!!
        }
        _ArrowTurnDownUp48 = ImageVector.Builder(
            name = "ArrowTurnDownUp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.87f, 6.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.95f, -0.76f)
                lineToRelative(-12f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.16f, 2.77f)
                lineToRelative(8.78f, -3.66f)
                lineToRelative(-11.82f, 28.13f)
                lineTo(10.89f, 7.94f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.78f, 1.12f)
                lineTo(20.7f, 40.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.62f, 0.04f)
                lineToRelative(12.3f, -29.26f)
                lineToRelative(3.5f, 7.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.74f, -1.24f)
                lineToRelative(-5f, -11f)
                close()
            }
        }.build()
        return _ArrowTurnDownUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownUp48: ImageVector? = null
