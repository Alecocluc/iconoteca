package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TicketHorizontal24: ImageVector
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
                moveTo(19.75f, 5f)
                curveTo(20.99f, 5f, 22f, 6f, 22f, 7.25f)
                verticalLineToRelative(1.78f)
                curveToRelative(0f, 0.54f, -0.4f, 0.92f, -0.85f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 3.94f)
                curveToRelative(0.45f, 0.08f, 0.85f, 0.46f, 0.85f, 1f)
                verticalLineToRelative(1.78f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 19f, 2f, 18f, 2f, 16.75f)
                verticalLineToRelative(-1.79f)
                curveToRelative(0f, -0.53f, 0.4f, -0.91f, 0.85f, -1f)
                lineToRelative(0.17f, -0.03f)
                arcToRelative(2f, 2f, 0f, false, false, -0.17f, -3.9f)
                arcToRelative(1.02f, 1.02f, 0f, false, true, -0.85f, -1f)
                verticalLineTo(7.25f)
                curveTo(2f, 6.01f, 3f, 5f, 4.25f, 5f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(4.25f, 6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 6.7f)
                verticalLineToRelative(1.4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.25f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -6.7f)
                verticalLineToRelative(-1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(6.5f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(11f, 3.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TicketHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _TicketHorizontal24: ImageVector? = null
