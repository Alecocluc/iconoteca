package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowRepeatAll48: ImageVector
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
                verticalLineTo(14f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(-1.75f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(6f, 35.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(11.87f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.02f, 0f)
                curveToRelative(-0.08f, -0.7f, -0.4f, -1.38f, -0.93f, -1.92f)
                lineToRelative(-3.5f, -3.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 29f, 25.5f)
                horizontalLineToRelative(-0.51f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -7.6f, 15.2f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, 2.53f, 1.3f)
                horizontalLineTo(12.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                close()
                moveToRelative(27.13f, -11.38f)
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
