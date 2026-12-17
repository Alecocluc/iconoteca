package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketDiagonal20: ImageVector
    get() {
        if (_TicketDiagonal20 != null) {
            return _TicketDiagonal20!!
        }
        _TicketDiagonal20 = ImageVector.Builder(
            name = "TicketDiagonal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.94f, 2.6f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(0.73f, 0.72f)
                curveToRelative(0.3f, 0.3f, 0.27f, 0.74f, 0.06f, 1.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 2.1f)
                lineToRelative(0.11f, -0.07f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0.9f, 0.13f)
                lineToRelative(0.75f, 0.74f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                lineToRelative(-1.82f, 1.81f)
                lineToRelative(-1.36f, -1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.35f, 1.36f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineToRelative(-0.74f, -0.74f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, -0.06f, -1.02f)
                lineToRelative(0.07f, -0.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.17f, -2f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, -1.02f, -0.06f)
                lineToRelative(-0.73f, -0.73f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(4.83f, -4.82f)
                lineToRelative(1.35f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineTo(8.12f, 4.4f)
                lineToRelative(1.82f, -1.82f)
                close()
                moveToRelative(1.3f, 4.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.23f, 1.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-1.23f, -1.23f)
                close()
            }
        }.build()
        return _TicketDiagonal20!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal20: ImageVector? = null
