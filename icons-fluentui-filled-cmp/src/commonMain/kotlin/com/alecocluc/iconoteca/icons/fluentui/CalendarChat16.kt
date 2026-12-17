package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarChat16: ImageVector
    get() {
        if (_CalendarChat16 != null) {
            return _CalendarChat16!!
        }
        _CalendarChat16 = ImageVector.Builder(
            name = "CalendarChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -2.18f, 8.44f)
                lineToRelative(-1.8f, 0.54f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.5f, -0.5f)
                lineToRelative(0.54f, -1.8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11.5f, 7f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5f, 7.77f)
                lineToRelative(-0.08f, 0.23f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(-2f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, -8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _CalendarChat16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat16: ImageVector? = null
