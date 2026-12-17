package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketDiagonal24: ImageVector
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
                moveTo(12.62f, 2.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.01f, 0.15f)
                lineToRelative(1f, 1f)
                curveToRelative(0.43f, 0.43f, 0.34f, 1.09f, -0.02f, 1.45f)
                curveToRelative(-0.3f, 0.3f, -0.49f, 0.7f, -0.49f, 1.15f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, 2.78f, 1.14f)
                lineToRelative(0.07f, -0.06f)
                curveToRelative(0.35f, -0.29f, 0.9f, -0.36f, 1.3f, -0.03f)
                lineToRelative(0.08f, 0.08f)
                lineToRelative(0.99f, 0.98f)
                lineToRelative(0.15f, 0.17f)
                curveToRelative(0.67f, 0.83f, 0.67f, 2.02f, 0f, 2.84f)
                lineToRelative(-0.15f, 0.17f)
                lineToRelative(-2.37f, 2.37f)
                lineToRelative(-1.2f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.2f, 1.2f)
                lineToRelative(-6.37f, 6.37f)
                curveToRelative(-0.82f, 0.82f, -2.12f, 0.87f, -3f, 0.15f)
                lineToRelative(-0.18f, -0.15f)
                lineToRelative(-0.98f, -0.99f)
                curveToRelative(-0.44f, -0.44f, -0.35f, -1.1f, 0.01f, -1.45f)
                lineToRelative(0.11f, -0.12f)
                arcToRelative(1.63f, 1.63f, 0f, false, false, -2.4f, -2.18f)
                curveToRelative(-0.36f, 0.37f, -1.01f, 0.46f, -1.45f, 0.02f)
                lineToRelative(-1f, -1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.17f)
                lineToRelative(6.37f, -6.37f)
                lineToRelative(1.21f, 1.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1.2f, -1.21f)
                lineToRelative(2.36f, -2.37f)
                lineToRelative(0.17f, -0.15f)
                close()
                moveToRelative(1.15f, 6.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.07f)
                lineToRelative(1.52f, 1.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1.52f, -1.52f)
                close()
            }
        }.build()
        return _TicketDiagonal24!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal24: ImageVector? = null
