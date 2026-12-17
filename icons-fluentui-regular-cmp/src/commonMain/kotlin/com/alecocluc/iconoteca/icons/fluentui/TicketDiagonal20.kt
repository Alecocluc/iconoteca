package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TicketDiagonal20: ImageVector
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
                lineToRelative(0.9f, 0.9f)
                curveToRelative(0.3f, 0.3f, 0.27f, 0.74f, 0.07f, 1.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.75f, 1.75f)
                lineToRelative(0.1f, -0.07f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, 0.85f, 0.08f)
                lineToRelative(0.06f, 0.05f)
                lineToRelative(0.92f, 0.92f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                lineToRelative(-7.36f, 7.35f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineToRelative(-0.92f, -0.92f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, -0.06f, -1.01f)
                lineToRelative(0.1f, -0.16f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.85f, -1.58f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, -1.01f, -0.07f)
                lineToRelative(-0.91f, -0.9f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.84f)
                lineTo(9.94f, 2.6f)
                close()
                moveToRelative(2.12f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, 0f)
                lineTo(8.83f, 5.12f)
                lineTo(9.9f, 6.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.13f, 5.82f)
                lineTo(3.3f, 10.65f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(0.77f, 0.77f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.1f, 3.1f)
                lineToRelative(0.77f, 0.77f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(4.83f, -4.83f)
                lineToRelative(-1.08f, -1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.71f)
                lineToRelative(1.08f, 1.08f)
                lineToRelative(1.82f, -1.82f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-0.78f, -0.78f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.1f, -3.1f)
                lineToRelative(-0.77f, -0.76f)
                close()
                moveToRelative(-1.45f, 4.3f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineToRelative(1.1f, 1.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.1f, -1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                close()
            }
        }.build()
        return _TicketDiagonal20!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal20: ImageVector? = null
