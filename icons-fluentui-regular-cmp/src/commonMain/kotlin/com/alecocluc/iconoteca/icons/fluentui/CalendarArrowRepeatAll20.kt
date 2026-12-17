package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarArrowRepeatAll20: ImageVector
    get() {
        if (_CalendarArrowRepeatAll20 != null) {
            return _CalendarArrowRepeatAll20!!
        }
        _CalendarArrowRepeatAll20 = ImageVector.Builder(
            name = "CalendarArrowRepeatAll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.17f, -0.6f)
                curveToRelative(-0.1f, -0.13f, -0.18f, -0.26f, -0.26f, -0.4f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2.88f)
                lineToRelative(0.56f, 0.56f)
                curveToRelative(0.17f, 0.16f, 0.28f, 0.36f, 0.36f, 0.56f)
                horizontalLineTo(17f)
                verticalLineTo(5.5f)
                close()
                moveTo(5.5f, 4f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                close()
                moveToRelative(8.85f, 5.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                horizontalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, -2.4f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.8f, -0.6f)
                arcTo(2f, 2f, 0f, false, true, 12f, 12f)
                horizontalLineToRelative(2.3f)
                lineToRelative(-0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveToRelative(3.05f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0.6f)
                arcTo(2f, 2f, 0f, false, true, 15f, 16f)
                horizontalLineToRelative(-2.3f)
                lineToRelative(0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, false, 2.4f, -4.8f)
                close()
            }
        }.build()
        return _CalendarArrowRepeatAll20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRepeatAll20: ImageVector? = null
