package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TicketDiagonal24: ImageVector
    get() {
        if (_TicketDiagonal24 != null) {
            return _TicketDiagonal24!!
        }
        _TicketDiagonal24 = ImageVector.Builder(
            name = "TicketDiagonal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.45f, 2.65f)
                curveToRelative(0.88f, -0.87f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(1.26f, 1.26f)
                curveToRelative(0.44f, 0.45f, 0.33f, 1.1f, -0.02f, 1.45f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, 1.77f)
                lineToRelative(0.07f, -0.06f)
                curveToRelative(0.34f, -0.29f, 0.89f, -0.37f, 1.3f, -0.03f)
                lineToRelative(0.09f, 0.07f)
                lineToRelative(1.25f, 1.25f)
                lineToRelative(0.15f, 0.17f)
                curveToRelative(0.72f, 0.89f, 0.67f, 2.19f, -0.15f, 3.01f)
                lineToRelative(-9.8f, 9.8f)
                curveToRelative(-0.87f, 0.87f, -2.3f, 0.87f, -3.18f, 0f)
                lineToRelative(-1.25f, -1.25f)
                curveToRelative(-0.44f, -0.45f, -0.33f, -1.1f, 0.02f, -1.46f)
                lineToRelative(0.08f, -0.09f)
                curveToRelative(0.18f, -0.21f, 0.29f, -0.49f, 0.29f, -0.79f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.13f, -0.88f)
                curveToRelative(-0.35f, 0.35f, -1.01f, 0.46f, -1.46f, 0.01f)
                lineToRelative(-1.25f, -1.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineToRelative(9.79f, -9.8f)
                close()
                moveToRelative(2.12f, 1.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2.37f, 2.37f)
                lineToRelative(0.83f, 0.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-0.83f, -0.83f)
                lineToRelative(-6.36f, 6.37f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(0.94f, 0.94f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.83f, 3.83f)
                lineToRelative(0.93f, 0.94f)
                curveToRelative(0.3f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(6.37f, -6.37f)
                lineToRelative(-0.82f, -0.82f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.82f, 0.82f)
                lineToRelative(2.37f, -2.37f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.76f, 0f, -1.06f)
                lineToRelative(-0.94f, -0.93f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.83f, -3.83f)
                lineToRelative(-0.94f, -0.95f)
                close()
                moveToRelative(-1.54f, 5.32f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _TicketDiagonal24!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal24: ImageVector? = null
