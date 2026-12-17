package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarVideo28: ImageVector
    get() {
        if (_CalendarVideo28 != null) {
            return _CalendarVideo28!!
        }
        _CalendarVideo28 = ImageVector.Builder(
            name = "CalendarVideo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.25f, 5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 1.25f)
                horizontalLineToRelative(10f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.75f, 5f)
                horizontalLineTo(1.25f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineTo(15f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 18.75f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.5f)
                curveTo(7f, 13.9f, 8.9f, 12f, 11.25f, 12f)
                horizontalLineToRelative(7.5f)
                verticalLineTo(6.5f)
                horizontalLineTo(1.25f)
                close()
                moveToRelative(10.5f, 6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8f, 16.75f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11.75f, 27f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22f, 23.26f)
                lineToRelative(3.25f, 2.26f)
                curveToRelative(1.16f, 0.81f, 2.75f, -0.02f, 2.75f, -1.43f)
                verticalLineTo(15.9f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.43f)
                lineTo(22f, 16.74f)
                arcTo(3.75f, 3.75f, 0f, false, false, 18.25f, 13f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _CalendarVideo28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarVideo28: ImageVector? = null
