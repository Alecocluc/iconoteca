package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarMonth16: ImageVector
    get() {
        if (_CalendarMonth16 != null) {
            return _CalendarMonth16!!
        }
        _CalendarMonth16 = ImageVector.Builder(
            name = "CalendarMonth16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveTo(5.25f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(8f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 9f)
                close()
                moveTo(5.25f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(8f, 5.5f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(2.75f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _CalendarMonth16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMonth16: ImageVector? = null
