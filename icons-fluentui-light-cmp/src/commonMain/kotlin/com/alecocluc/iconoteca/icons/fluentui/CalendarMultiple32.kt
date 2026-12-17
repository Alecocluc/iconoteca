package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CalendarMultiple32: ImageVector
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
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 22.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(22.5f, 4f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(22f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 22.5f, 4f)
                close()
                moveToRelative(3.5f, 6f)
                horizontalLineTo(4f)
                verticalLineToRelative(12.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 26f)
                horizontalLineToRelative(15f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(10f)
                close()
                moveTo(7.67f, 29f)
                curveToRelative(0.77f, 0.63f, 1.76f, 1f, 2.83f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.5f, -7.5f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -1.07f, -0.37f, -2.06f, -1f, -2.83f)
                verticalLineTo(22.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, 6.5f)
                horizontalLineTo(7.67f)
                close()
            }
        }.build()
        return _CalendarMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMultiple32: ImageVector? = null
