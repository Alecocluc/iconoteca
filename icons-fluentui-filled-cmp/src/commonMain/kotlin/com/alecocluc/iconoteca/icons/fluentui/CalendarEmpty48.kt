package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarEmpty48: ImageVector
    get() {
        if (_CalendarEmpty48 != null) {
            return _CalendarEmpty48!!
        }
        _CalendarEmpty48 = ImageVector.Builder(
            name = "CalendarEmpty48",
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
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineTo(16.5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _CalendarEmpty48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEmpty48: ImageVector? = null
