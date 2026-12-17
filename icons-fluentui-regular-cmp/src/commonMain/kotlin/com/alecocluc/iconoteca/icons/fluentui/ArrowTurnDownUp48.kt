package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnDownUp48: ImageVector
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
                moveTo(38.38f, 6.71f)
                curveToRelative(-0.29f, -0.6f, -1f, -0.87f, -1.61f, -0.61f)
                lineToRelative(-12f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0.96f, 2.3f)
                lineToRelative(9.48f, -3.95f)
                lineTo(23f, 39.27f)
                lineTo(10.4f, 8.53f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.3f, 0.94f)
                lineToRelative(12.82f, 31.31f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.16f, 0f)
                lineToRelative(12.38f, -30.2f)
                lineToRelative(4.16f, 8.71f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.26f, -1.08f)
                lineToRelative(-5.5f, -11.5f)
                close()
            }
        }.build()
        return _ArrowTurnDownUp48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnDownUp48: ImageVector? = null
