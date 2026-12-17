package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketDiagonal48: ImageVector
    get() {
        if (_TicketDiagonal48 != null) {
            return _TicketDiagonal48!!
        }
        _TicketDiagonal48 = ImageVector.Builder(
            name = "TicketDiagonal48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.2f, 5.25f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 6.01f, 0f)
                lineToRelative(2.05f, 2.04f)
                curveToRelative(0.8f, 0.8f, 0.59f, 1.99f, -0.1f, 2.6f)
                arcTo(3.49f, 3.49f, 0f, false, false, 35.5f, 16f)
                curveToRelative(1.03f, 0f, 1.96f, -0.45f, 2.6f, -1.16f)
                lineToRelative(0.12f, -0.13f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 2.49f, 0.03f)
                lineToRelative(2.05f, 2.05f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, 6f)
                lineToRelative(-5.6f, 5.6f)
                lineToRelative(-3.33f, -3.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 1.77f)
                lineToRelative(3.33f, 3.33f)
                lineToRelative(-12.6f, 12.6f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -6f, 0f)
                lineToRelative(-2.05f, -2.05f)
                curveToRelative(-0.8f, -0.8f, -0.6f, -1.99f, 0.1f, -2.6f)
                lineToRelative(0.13f, -0.13f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5.07f, -4.82f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -2.61f, 0.1f)
                lineToRelative(-2.05f, -2.04f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, -6.01f)
                lineToRelative(12.6f, -12.6f)
                lineToRelative(3.34f, 3.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.77f)
                lineToRelative(-3.33f, -3.33f)
                lineToRelative(5.6f, -5.6f)
                close()
                moveToRelative(1.63f, 12.81f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 1.77f)
                lineToRelative(3.12f, 3.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.77f)
                lineToRelative(-3.1f, -3.1f)
                close()
            }
        }.build()
        return _TicketDiagonal48!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal48: ImageVector? = null
