package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarAdd28: ImageVector
    get() {
        if (_CalendarAdd28 != null) {
            return _CalendarAdd28!!
        }
        _CalendarAdd28 = ImageVector.Builder(
            name = "CalendarAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 14.5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                verticalLineToRelative(12.25f)
                curveTo(3f, 23.55f, 4.46f, 25f, 6.25f, 25f)
                horizontalLineToRelative(8.25f)
                arcTo(7.5f, 7.5f, 0f, false, true, 25f, 14.5f)
                close()
                moveToRelative(0f, -8.25f)
                curveTo(25f, 4.45f, 23.54f, 3f, 21.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(22f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(2f, 14.25f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _CalendarAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarAdd28: ImageVector? = null
