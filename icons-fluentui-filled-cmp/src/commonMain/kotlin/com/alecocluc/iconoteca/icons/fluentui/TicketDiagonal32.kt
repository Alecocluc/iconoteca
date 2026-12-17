package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketDiagonal32: ImageVector
    get() {
        if (_TicketDiagonal32 != null) {
            return _TicketDiagonal32!!
        }
        _TicketDiagonal32 = ImageVector.Builder(
            name = "TicketDiagonal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.49f, 2.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(1.12f, 1.12f)
                curveToRelative(0.67f, 0.68f, 0.5f, 1.66f, -0.01f, 2.2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24f, 10.5f)
                curveToRelative(0.67f, 0f, 1.28f, -0.27f, 1.73f, -0.7f)
                lineToRelative(0.1f, -0.1f)
                arcToRelative(1.57f, 1.57f, 0f, false, true, 1.96f, -0.03f)
                lineToRelative(0.13f, 0.12f)
                lineToRelative(1.13f, 1.13f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-3.56f, 3.55f)
                lineToRelative(-1.7f, -1.69f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1.68f, 1.69f)
                lineToRelative(-8.56f, 8.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(9.8f, 27.92f)
                curveToRelative(-0.67f, -0.67f, -0.5f, -1.65f, 0.01f, -2.19f)
                lineToRelative(0.16f, -0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.69f, -3.36f)
                curveToRelative(-0.54f, 0.51f, -1.52f, 0.68f, -2.2f, 0f)
                lineTo(2.95f, 21.1f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(8.56f, -8.56f)
                lineToRelative(1.7f, 1.69f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-1.68f, -1.69f)
                lineToRelative(3.56f, -3.56f)
                close()
                moveToRelative(1.3f, 8.43f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineToRelative(2.81f, 2.82f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-2.82f, -2.82f)
                close()
            }
        }.build()
        return _TicketDiagonal32!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal32: ImageVector? = null
