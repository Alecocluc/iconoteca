package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarAssistant20: ImageVector
    get() {
        if (_CalendarAssistant20 != null) {
            return _CalendarAssistant20!!
        }
        _CalendarAssistant20 = ImageVector.Builder(
            name = "CalendarAssistant20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                verticalLineToRelative(2.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.6f, 17f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-2.5f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-1.1f, -7.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, -0.33f)
                horizontalLineToRelative(1.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, 0.66f)
                lineToRelative(-0.28f, 0.84f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.42f, 0.77f)
                lineToRelative(-2.25f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, -0.4f)
                lineToRelative(0.5f, -1.87f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.67f)
                lineToRelative(0.88f, -2.5f)
                close()
            }
        }.build()
        return _CalendarAssistant20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarAssistant20: ImageVector? = null
