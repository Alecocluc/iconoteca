package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarLock32: ImageVector
    get() {
        if (_CalendarLock32 != null) {
            return _CalendarLock32!!
        }
        _CalendarLock32 = ImageVector.Builder(
            name = "CalendarLock32",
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
                verticalLineTo(9f)
                horizontalLineToRelative(26f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(29f, 11f)
                horizontalLineTo(3f)
                verticalLineToRelative(13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(8.63f)
                arcToRelative(4.01f, 4.01f, 0f, false, true, -0.13f, -1f)
                verticalLineToRelative(-6f)
                arcToRelative(4f, 4f, 0f, false, true, 3.08f, -3.9f)
                arcToRelative(5f, 5f, 0f, false, true, 9.84f, 0f)
                lineToRelative(0.08f, 0.03f)
                verticalLineTo(11f)
                close()
                moveToRelative(-8.5f, 8.5f)
                horizontalLineTo(20f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(2f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(19f)
                close()
                moveToRelative(3.5f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _CalendarLock32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarLock32: ImageVector? = null
