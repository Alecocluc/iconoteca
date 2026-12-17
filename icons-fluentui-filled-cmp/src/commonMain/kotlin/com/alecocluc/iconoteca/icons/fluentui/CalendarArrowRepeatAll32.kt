package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowRepeatAll32: ImageVector
    get() {
        if (_CalendarArrowRepeatAll32 != null) {
            return _CalendarArrowRepeatAll32!!
        }
        _CalendarArrowRepeatAll32 = ImageVector.Builder(
            name = "CalendarArrowRepeatAll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                close()
                moveTo(3f, 11f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(7.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.53f, -0.15f)
                curveToRelative(-0.08f, -0.5f, -0.31f, -1f, -0.7f, -1.39f)
                lineToRelative(-2.5f, -2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20f, 16.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -5.69f, 9.65f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.72f, 1.23f)
                curveToRelative(0.08f, 0.5f, 0.31f, 1f, 0.7f, 1.39f)
                lineToRelative(0.23f, 0.23f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(20.2f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(0.79f, 0.8f)
                horizontalLineTo(19.5f)
                arcToRelative(5f, 5f, 0f, false, false, -4.37f, 7.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.74f, -0.97f)
                arcTo(3f, 3f, 0f, false, true, 19.5f, 20f)
                horizontalLineToRelative(3.09f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveToRelative(5.67f, 4.78f)
                arcToRelative(1f, 1f, 0f, false, false, -1.74f, 0.97f)
                arcTo(3f, 3f, 0f, false, true, 24.5f, 26f)
                horizontalLineToRelative(-3.09f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-0.8f, -0.8f)
                horizontalLineToRelative(3.09f)
                arcToRelative(5f, 5f, 0f, false, false, 4.37f, -7.42f)
                close()
            }
        }.build()
        return _CalendarArrowRepeatAll32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRepeatAll32: ImageVector? = null
