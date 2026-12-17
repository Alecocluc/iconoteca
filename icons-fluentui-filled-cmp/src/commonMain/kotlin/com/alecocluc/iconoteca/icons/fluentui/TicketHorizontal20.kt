package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketHorizontal20: ImageVector
    get() {
        if (_TicketHorizontal20 != null) {
            return _TicketHorizontal20!!
        }
        _TicketHorizontal20 = ImageVector.Builder(
            name = "TicketHorizontal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.43f, -0.34f, 0.72f, -0.7f, 0.76f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.48f)
                curveToRelative(0.36f, 0.04f, 0.7f, 0.33f, 0.7f, 0.76f)
                verticalLineToRelative(0.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.43f, 0.34f, -0.72f, 0.7f, -0.76f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.48f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.7f, -0.76f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TicketHorizontal20!!
    }

@Suppress("ObjectPropertyName")
private var _TicketHorizontal20: ImageVector? = null
