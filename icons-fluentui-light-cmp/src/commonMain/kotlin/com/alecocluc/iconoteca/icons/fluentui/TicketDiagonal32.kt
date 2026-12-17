package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TicketDiagonal32: ImageVector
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
                moveTo(16.94f, 2.8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.9f, 0f)
                lineToRelative(1.57f, 1.58f)
                curveToRelative(0.27f, 0.27f, 0.28f, 0.68f, 0.09f, 0.96f)
                arcToRelative(3f, 3f, 0f, false, false, 4.16f, 4.16f)
                lineToRelative(0.1f, -0.06f)
                curveToRelative(0.24f, -0.1f, 0.53f, -0.1f, 0.75f, 0.06f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(1.58f, 1.57f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, 3.89f)
                lineTo(15.06f, 29.19f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.9f, 0f)
                lineTo(9.6f, 27.62f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.09f, -0.96f)
                lineToRelative(0.11f, -0.19f)
                arcToRelative(3f, 3f, 0f, false, false, -4.27f, -3.97f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.96f, -0.1f)
                lineToRelative(-1.57f, -1.57f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -3.89f)
                lineTo(16.94f, 2.81f)
                close()
                moveToRelative(3.18f, 0.71f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.47f, 0f)
                lineToRelative(-4.22f, 4.22f)
                lineToRelative(1.86f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.86f, -1.86f)
                lineToRelative(-9.22f, 9.22f)
                curveToRelative(-0.68f, 0.68f, -0.68f, 1.8f, 0f, 2.47f)
                lineToRelative(1.44f, 1.45f)
                arcToRelative(4f, 4f, 0f, false, true, 5.48f, 5.48f)
                lineToRelative(1.45f, 1.44f)
                curveToRelative(0.68f, 0.68f, 1.79f, 0.68f, 2.47f, 0f)
                lineToRelative(9.22f, -9.22f)
                lineToRelative(-1.86f, -1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.86f, 1.85f)
                lineToRelative(4.22f, -4.2f)
                curveToRelative(0.68f, -0.7f, 0.68f, -1.8f, 0f, -2.48f)
                lineToRelative(-1.45f, -1.45f)
                arcToRelative(4f, 4f, 0f, false, true, -5.48f, -5.48f)
                lineToRelative(-1.44f, -1.44f)
                close()
                moveToRelative(-3.41f, 8.2f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineToRelative(2.88f, 2.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2.88f, -2.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _TicketDiagonal32!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal32: ImageVector? = null
