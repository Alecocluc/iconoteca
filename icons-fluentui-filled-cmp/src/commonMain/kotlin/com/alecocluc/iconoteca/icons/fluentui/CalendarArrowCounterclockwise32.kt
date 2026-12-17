package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowCounterclockwise32: ImageVector
    get() {
        if (_CalendarArrowCounterclockwise32 != null) {
            return _CalendarArrowCounterclockwise32!!
        }
        _CalendarArrowCounterclockwise32 = ImageVector.Builder(
            name = "CalendarArrowCounterclockwise32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(1f)
                horizontalLineTo(10.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.07f, -0.77f)
                lineTo(6f, 9.46f)
                verticalLineToRelative(2.13f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineTo(4f, 11.6f)
                verticalLineTo(9f)
                close()
                moveToRelative(0f, 7.3f)
                verticalLineTo(23f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(12f)
                horizontalLineTo(10.3f)
                curveToRelative(-0.13f, 0.28f, -0.3f, 0.54f, -0.53f, 0.77f)
                lineToRelative(-3f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.77f, 0.52f)
                close()
                moveToRelative(8f, 0.2f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(10.5f, 20f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(7f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(16f, 15f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(7f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _CalendarArrowCounterclockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowCounterclockwise32: ImageVector? = null
