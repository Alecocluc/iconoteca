package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarArrowRepeatAll48: ImageVector
    get() {
        if (_CalendarArrowRepeatAll48 != null) {
            return _CalendarArrowRepeatAll48!!
        }
        _CalendarArrowRepeatAll48 = ImageVector.Builder(
            name = "CalendarArrowRepeatAll48",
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
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(11.18f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -2.53f, -1.3f)
                arcToRelative(9.52f, 9.52f, 0f, false, true, -0.77f, -1.2f)
                horizontalLineToRelative(-7.88f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(31f)
                verticalLineToRelative(11.66f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 2.5f, 0.2f)
                verticalLineTo(12.26f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(-31f)
                verticalLineToRelative(-1.75f)
                close()
                moveToRelative(24.63f, 12.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(1.36f, 1.37f)
                horizontalLineTo(28.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -6f, 12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, -1.5f)
                arcToRelative(5f, 5f, 0f, false, true, 4f, -8f)
                horizontalLineToRelative(4.23f)
                lineToRelative(-1.36f, 1.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-3.5f, -3.5f)
                close()
                moveToRelative(8.37f, 6.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2f, 1.5f)
                arcToRelative(5f, 5f, 0f, false, true, -4f, 8f)
                horizontalLineToRelative(-4.23f)
                lineToRelative(1.36f, -1.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-1.36f, -1.37f)
                horizontalLineToRelative(4.23f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 6f, -12f)
                close()
            }
        }.build()
        return _CalendarArrowRepeatAll48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRepeatAll48: ImageVector? = null
