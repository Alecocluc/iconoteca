package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowRepeatAll16: ImageVector
    get() {
        if (_CalendarArrowRepeatAll16 != null) {
            return _CalendarArrowRepeatAll16!!
        }
        _CalendarArrowRepeatAll16 = ImageVector.Builder(
            name = "CalendarArrowRepeatAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(1.44f, 1.44f)
                curveToRelative(0.16f, 0.16f, 0.28f, 0.36f, 0.36f, 0.56f)
                horizontalLineTo(14f)
                close()
                moveToRelative(-7.03f, 6f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(7.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.38f, 1f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -3.2f, 6.4f)
                curveToRelative(0.29f, 0.38f, 0.72f, 0.6f, 1.17f, 0.6f)
                close()
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-2.65f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -2.4f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.8f, -0.6f)
                arcTo(2f, 2f, 0f, false, true, 9f, 9f)
                horizontalLineToRelative(2.3f)
                lineToRelative(-0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveTo(14.4f, 9.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0.6f)
                arcTo(2f, 2f, 0f, false, true, 12f, 13f)
                horizontalLineTo(9.7f)
                lineToRelative(0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(9.71f, 14f)
                horizontalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, 2.4f, -4.8f)
                close()
            }
        }.build()
        return _CalendarArrowRepeatAll16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRepeatAll16: ImageVector? = null
