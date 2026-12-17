package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarMultiple32: ImageVector
    get() {
        if (_CalendarMultiple32 != null) {
            return _CalendarMultiple32!!
        }
        _CalendarMultiple32 = ImageVector.Builder(
            name = "CalendarMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 26f, 6.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 21.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(6.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 6.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 21.5f, 4f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(4f, 21.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                verticalLineToRelative(12.5f)
                close()
                moveToRelative(24f, -12f)
                verticalLineTo(5.75f)
                curveToRelative(1.2f, 0.81f, 2f, 2.19f, 2f, 3.75f)
                verticalLineTo(22f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.74f, -2f)
                horizontalLineTo(22f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _CalendarMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMultiple32: ImageVector? = null
