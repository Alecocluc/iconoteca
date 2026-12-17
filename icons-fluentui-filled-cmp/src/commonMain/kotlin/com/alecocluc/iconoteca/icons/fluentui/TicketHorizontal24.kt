package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TicketHorizontal24: ImageVector
    get() {
        if (_TicketHorizontal24 != null) {
            return _TicketHorizontal24!!
        }
        _TicketHorizontal24 = ImageVector.Builder(
            name = "TicketHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(3.75f)
                curveTo(20.99f, 5f, 22f, 6f, 22f, 7.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.57f, -0.45f, 0.97f, -0.94f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                curveToRelative(0.49f, 0.03f, 0.94f, 0.43f, 0.94f, 1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(19f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 19f, 2f, 18f, 2f, 16.75f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.57f, 0.45f, -0.97f, 0.94f, -1f)
                lineToRelative(0.21f, -0.04f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -0.21f, -4.45f)
                arcTo(1.02f, 1.02f, 0f, false, true, 2f, 8.75f)
                verticalLineToRelative(-1.5f)
                curveTo(2f, 6.01f, 3f, 5f, 4.25f, 5f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(2.25f)
                close()
                moveToRelative(0.75f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TicketHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _TicketHorizontal24: ImageVector? = null
