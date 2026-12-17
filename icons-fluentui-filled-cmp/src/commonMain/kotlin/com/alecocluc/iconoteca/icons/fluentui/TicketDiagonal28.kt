package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketDiagonal28: ImageVector
    get() {
        if (_TicketDiagonal28 != null) {
            return _TicketDiagonal28!!
        }
        _TicketDiagonal28 = ImageVector.Builder(
            name = "TicketDiagonal28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.54f, 2.8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.9f, 0f)
                lineToRelative(1.16f, 1.17f)
                curveToRelative(0.4f, 0.41f, 0.36f, 1.02f, 0.04f, 1.4f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, 2.85f, 3.11f)
                lineToRelative(0.22f, -0.18f)
                curveToRelative(0.35f, -0.25f, 0.86f, -0.28f, 1.24f, 0.03f)
                lineToRelative(0.07f, 0.07f)
                lineToRelative(1.17f, 1.17f)
                lineToRelative(0.2f, 0.2f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.2f, 3.69f)
                lineToRelative(-2.83f, 2.84f)
                lineToRelative(-1.6f, -1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.05f, 1.07f)
                lineToRelative(1.59f, 1.59f)
                lineToRelative(-7.84f, 7.83f)
                curveToRelative(-1f, 1.01f, -2.6f, 1.07f, -3.68f, 0.2f)
                lineToRelative(-0.21f, -0.2f)
                lineToRelative(-1.17f, -1.17f)
                curveToRelative(-0.4f, -0.4f, -0.37f, -1.01f, -0.04f, -1.38f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, -3f, -3f)
                curveToRelative(-0.37f, 0.32f, -0.98f, 0.37f, -1.39f, -0.04f)
                lineToRelative(-1.16f, -1.17f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -3.89f)
                lineToRelative(7.83f, -7.84f)
                lineToRelative(1.6f, 1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.05f, -1.07f)
                lineTo(11.7f, 5.64f)
                lineToRelative(2.84f, -2.83f)
                close()
                moveToRelative(1.23f, 6.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.07f)
                lineToRelative(2.52f, 2.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-2.52f, -2.52f)
                close()
            }
        }.build()
        return _TicketDiagonal28!!
    }

@Suppress("ObjectPropertyName")
private var _TicketDiagonal28: ImageVector? = null
