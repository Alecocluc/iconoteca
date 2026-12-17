package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarArrowCounterclockwise48: ImageVector
    get() {
        if (_CalendarArrowCounterclockwise48 != null) {
            return _CalendarArrowCounterclockwise48!!
        }
        _CalendarArrowCounterclockwise48 = ImageVector.Builder(
            name = "CalendarArrowCounterclockwise48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineTo(18f)
                lineToRelative(-1.93f, -1.7f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.64f, 1.9f)
                lineToRelative(4f, 3.5f)
                curveToRelative(0.47f, 0.4f, 1.17f, 0.4f, 1.64f, 0f)
                lineToRelative(4f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.64f, -1.9f)
                lineTo(8.5f, 18f)
                verticalLineToRelative(-5.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(-28f)
                verticalLineToRelative(0.01f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, 2.91f, 2.49f)
                horizontalLineTo(39.5f)
                verticalLineToRelative(19.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(8.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(18f, 23.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(6f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(11f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(15.5f, 34f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(11f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
        }.build()
        return _CalendarArrowCounterclockwise48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowCounterclockwise48: ImageVector? = null
