package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketDiagonal16: ImageVector
    get() {
        if (_TicketDiagonal16 != null) {
            return _TicketDiagonal16!!
        }
        _TicketDiagonal16 = ImageVector.Builder(
            name = "TicketDiagonal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.17f, 1.51f)
                curveToRelative(0.68f, -0.68f, 1.79f, -0.68f, 2.47f, 0f)
                lineToRelative(0.5f, 0.5f)
                curveToRelative(0.34f, 0.34f, 0.24f, 0.84f, -0.02f, 1.1f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.77f, 1.77f)
                lineToRelative(0.1f, -0.09f)
                arcToRelative(0.78f, 0.78f, 0f, false, true, 0.94f, 0.02f)
                lineToRelative(0.06f, 0.05f)
                lineToRelative(0.5f, 0.5f)
                curveToRelative(0.68f, 0.68f, 0.68f, 1.8f, 0f, 2.47f)
                lineTo(12.5f, 9.81f)
                lineToRelative(-0.77f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.77f, 0.78f)
                lineToRelative(-3.98f, 3.98f)
                curveToRelative(-0.64f, 0.64f, -1.65f, 0.68f, -2.34f, 0.12f)
                lineToRelative(-0.13f, -0.12f)
                lineToRelative(-0.5f, -0.5f)
                curveToRelative(-0.34f, -0.34f, -0.25f, -0.84f, 0.02f, -1.1f)
                lineToRelative(0.08f, -0.1f)
                curveToRelative(0.18f, -0.21f, 0.29f, -0.49f, 0.29f, -0.79f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.14f, -0.88f)
                curveToRelative(-0.26f, 0.26f, -0.76f, 0.36f, -1.1f, 0.02f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.47f)
                lineTo(5.5f, 4.19f)
                lineToRelative(0.77f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-0.78f, -0.79f)
                lineToRelative(1.98f, -1.97f)
                close()
                moveToRelative(0.57f, 4.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.22f, 1.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineTo(8.74f, 6.02f)
                close()
            }
        }.build()
        return _TicketDiagonal16!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal16: ImageVector? = null
