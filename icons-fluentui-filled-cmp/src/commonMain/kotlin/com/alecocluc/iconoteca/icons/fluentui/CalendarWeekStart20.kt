package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarWeekStart20: ImageVector
    get() {
        if (_CalendarWeekStart20 != null) {
            return _CalendarWeekStart20!!
        }
        _CalendarWeekStart20 = ImageVector.Builder(
            name = "CalendarWeekStart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-8f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineToRelative(7.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6.5f, 6f)
                close()
            }
        }.build()
        return _CalendarWeekStart20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarWeekStart20: ImageVector? = null
