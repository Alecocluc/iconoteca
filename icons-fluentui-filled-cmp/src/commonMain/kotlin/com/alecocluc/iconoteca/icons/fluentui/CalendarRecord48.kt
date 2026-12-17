package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarRecord48: ImageVector
    get() {
        if (_CalendarRecord48 != null) {
            return _CalendarRecord48!!
        }
        _CalendarRecord48 = ImageVector.Builder(
            name = "CalendarRecord48",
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
                horizontalLineToRelative(11.8f)
                arcTo(13f, 13f, 0f, false, true, 42f, 24.04f)
                verticalLineTo(16.5f)
                horizontalLineTo(5.99f)
                close()
                moveToRelative(29f, 10f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                close()
                moveTo(35f, 46f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(6f, -11f)
                arcToRelative(6f, 6f, 0f, true, true, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _CalendarRecord48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarRecord48: ImageVector? = null
