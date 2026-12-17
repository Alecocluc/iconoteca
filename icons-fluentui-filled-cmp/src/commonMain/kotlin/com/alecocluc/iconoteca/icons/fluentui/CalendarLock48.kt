package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarLock48: ImageVector
    get() {
        if (_CalendarLock48 != null) {
            return _CalendarLock48!!
        }
        _CalendarLock48 = ImageVector.Builder(
            name = "CalendarLock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                close()
                moveToRelative(0f, 4.25f)
                verticalLineToRelative(19.25f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineTo(26f)
                verticalLineToRelative(-9f)
                arcToRelative(5f, 5f, 0f, false, true, 4.06f, -4.91f)
                arcTo(7f, 7f, 0f, false, true, 42f, 24.1f)
                verticalLineToRelative(-7.6f)
                horizontalLineTo(6f)
                close()
                moveTo(32f, 30f)
                horizontalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(33f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, -10f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(2.5f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(5.5f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _CalendarLock48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarLock48: ImageVector? = null
