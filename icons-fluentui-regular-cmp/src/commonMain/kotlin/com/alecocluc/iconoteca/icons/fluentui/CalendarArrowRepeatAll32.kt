package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarArrowRepeatAll32: ImageVector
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
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(9.96f)
                lineToRelative(-0.23f, -0.23f)
                curveToRelative(-0.39f, -0.4f, -0.62f, -0.88f, -0.7f, -1.39f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.94f, -0.38f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(6.5f)
                curveToRelative(0.25f, 0.34f, 0.41f, 0.72f, 0.47f, 1.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.53f, 0.15f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(18.2f, 8.3f)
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
