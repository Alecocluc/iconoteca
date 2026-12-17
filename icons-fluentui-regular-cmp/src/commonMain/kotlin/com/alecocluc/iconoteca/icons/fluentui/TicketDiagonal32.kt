package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TicketDiagonal32: ImageVector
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
                lineToRelative(1.47f, 1.48f)
                curveToRelative(0.69f, 0.68f, 0.49f, 1.67f, -0.01f, 2.2f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 2.83f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(0.55f, -0.43f, 1.46f, -0.56f, 2.1f, 0.08f)
                lineToRelative(1.48f, 1.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineTo(15.51f, 29.04f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineToRelative(-1.47f, -1.48f)
                curveToRelative(-0.68f, -0.68f, -0.49f, -1.67f, 0.01f, -2.2f)
                lineToRelative(0.12f, -0.14f)
                arcToRelative(2f, 2f, 0f, false, false, -2.95f, -2.68f)
                curveToRelative(-0.52f, 0.5f, -1.5f, 0.7f, -2.2f, 0f)
                lineTo(2.96f, 21.1f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineTo(16.5f, 2.95f)
                close()
                moveToRelative(3.18f, 1.42f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 0f)
                lineToRelative(-3.56f, 3.56f)
                lineToRelative(0.95f, 0.95f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.41f)
                lineToRelative(-0.95f, -0.95f)
                lineToRelative(-8.56f, 8.56f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.77f)
                lineToRelative(1.17f, 1.18f)
                arcToRelative(4f, 4f, 0f, false, true, 5.61f, 5.61f)
                lineToRelative(1.18f, 1.18f)
                curveToRelative(0.49f, 0.48f, 1.28f, 0.48f, 1.77f, 0f)
                lineToRelative(8.56f, -8.57f)
                lineToRelative(-0.95f, -0.95f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.41f)
                lineToRelative(0.95f, 0.95f)
                lineToRelative(3.57f, -3.56f)
                curveToRelative(0.48f, -0.49f, 0.48f, -1.28f, 0f, -1.77f)
                lineToRelative(-1.18f, -1.18f)
                arcToRelative(4f, 4f, 0f, false, true, -5.61f, -5.61f)
                lineToRelative(-1.18f, -1.17f)
                close()
                moveToRelative(-2.96f, 7.34f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                lineToRelative(2.17f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.41f)
                lineToRelative(-2.17f, -2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                close()
            }
        }.build()
        return _TicketDiagonal32!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal32: ImageVector? = null
