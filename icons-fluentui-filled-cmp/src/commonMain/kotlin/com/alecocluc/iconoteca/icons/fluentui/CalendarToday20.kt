package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarToday20: ImageVector
    get() {
        if (_CalendarToday20 != null) {
            return _CalendarToday20!!
        }
        _CalendarToday20 = ImageVector.Builder(
            name = "CalendarToday20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(7f, 4.5f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.98f, -2.64f)
                horizontalLineToRelative(0.01f)
                lineToRelative(1.5f, -1.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.94f, 0f)
                lineToRelative(1.5f, 1.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.97f, 2.64f)
                verticalLineTo(17f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
                moveTo(12f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(5f, -3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-5.82f, 8.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, -0.76f)
                lineToRelative(-1.5f, -1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0f)
                lineToRelative(-1.5f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.64f, 0.76f)
                lineToRelative(0.68f, -0.56f)
                verticalLineToRelative(3.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3.93f)
                lineToRelative(0.68f, 0.56f)
                close()
            }
        }.build()
        return _CalendarToday20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday20: ImageVector? = null
